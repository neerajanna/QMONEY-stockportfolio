package com.crio.warmup.stock.portfolio;

import com.crio.warmup.stock.dto.AnnualizedReturn;
import com.crio.warmup.stock.dto.Candle;
import com.crio.warmup.stock.dto.PortfolioTrade;
import com.crio.warmup.stock.dto.TiingoCandle;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class PortfolioManagerImpl implements PortfolioManager {

    private RestTemplate restTemplate;

    // DO NOT MODIFY
    protected PortfolioManagerImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<AnnualizedReturn> calculateAnnualizedReturn(
            List<PortfolioTrade> trades, LocalDate endDate) {

        List<AnnualizedReturn> returns = new ArrayList<>();

        for (PortfolioTrade trade : trades) {

            List<Candle> candles;
            try {
                candles = getStockQuote(trade.getSymbol(), trade.getPurchaseDate(), endDate);
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Error fetching data for: " + trade.getSymbol(), e);
            }

            if (candles == null || candles.isEmpty()) {
                throw new RuntimeException("No candle data for: " + trade.getSymbol());
            }

            double buyPrice = candles.get(0).getOpen();
            double sellPrice = candles.get(candles.size() - 1).getClose();

            AnnualizedReturn ar =
                    calculateAnnualizedReturns(trade, endDate, buyPrice, sellPrice);

            returns.add(ar);
        }

        returns.sort(Comparator.comparing(AnnualizedReturn::getAnnualizedReturn).reversed());
        return returns;
    }


    private AnnualizedReturn calculateAnnualizedReturns(PortfolioTrade trade,
                                                        LocalDate endDate,
                                                        double buyPrice,
                                                        double sellPrice) {

        double totalReturn = (sellPrice - buyPrice) / buyPrice;

        double days = ChronoUnit.DAYS.between(trade.getPurchaseDate(), endDate);
        double years = days / 365.24;

        double annualizedReturn = Math.pow(1 + totalReturn, 1.0 / years) - 1;

        return new AnnualizedReturn(trade.getSymbol(), annualizedReturn, totalReturn);
    }

    @Override
    public List<Candle> getStockQuote(String symbol, LocalDate from, LocalDate to)
            throws JsonProcessingException {

        String url = buildUri(symbol, from, to);

        TiingoCandle[] response = restTemplate.getForObject(url, TiingoCandle[].class);

        if (response == null) return Collections.emptyList();

        return Arrays.asList(response);
    }


    protected String buildUri(String symbol, LocalDate startDate, LocalDate endDate) {

        return String.format(
                "https://api.tiingo.com/tiingo/daily/%s/prices?startDate=%s&endDate=%s&token=%s",
                symbol,
                startDate,
                endDate,
                getToken()
        );
    }

    private String getToken() {
        return "68b938d5f9ee9c4189663c164103c851c312290d";
    }

    private Comparator<AnnualizedReturn> getComparator() {
        return Comparator.comparing(AnnualizedReturn::getAnnualizedReturn).reversed();
    }
}
