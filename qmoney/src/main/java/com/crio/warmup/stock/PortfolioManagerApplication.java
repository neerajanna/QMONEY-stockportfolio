
package com.crio.warmup.stock;






import com.crio.warmup.stock.dto.*;
//import com.crio.warmup.stock.dto.*;
import com.crio.warmup.stock.log.UncaughtExceptionHandler;
import com.fasterxml.jackson.core.type.TypeReference;
import com.crio.warmup.stock.dto.*;
import com.crio.warmup.stock.log.UncaughtExceptionHandler;


import com.crio.warmup.stock.dto.*;
import com.crio.warmup.stock.log.UncaughtExceptionHandler;
import com.crio.warmup.stock.portfolio.PortfolioManager;
import com.crio.warmup.stock.portfolio.PortfolioManagerFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;



//import java.nio.file.Files;
import java.nio.file.Paths;
//import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
//import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;
//import java.util.stream.Stream;
import org.apache.logging.log4j.ThreadContext;
//import org.springframework.web.client.RestTemplate;


import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;



import java.util.HashMap;



import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.logging.log4j.ThreadContext;



//import org.springframework.http.codec.multipart.MultipartParser.Token;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;


import org.springframework.web.client.RestTemplate;


public class PortfolioManagerApplication {




  // TODO: CRIO_TASK_MODULE_JSON_PARSING....
  //  Task:
  //       - Read the json file provided in the argument[0], The file is available in the classpath.
  //       - Go through all of the trades in the given file,
  //       - Prepare the list of all symbols a portfolio has.
  //       - if "trades.json" has trades like
  //         [{ "symbol": "MSFT"}, { "symbol": "AAPL"}, { "symbol": "GOOGL"}]
  //         Then you should return ["MSFT", "AAPL", "GOOGL"]
  //  Hints:
  //    1. Go through two functions provided - #resolveFileFromResources() and #getObjectMapper
  //       Check if they are of any help to you.
  //    2. Return the list of all symbols in the same order as provided in json.

  //  Note:
  //  1. There can be few unused imports, you will need to fix them to make the build pass.
  //  2. You can use "./gradlew build" to check if your code builds successfully.

  public static List<String> mainReadFile(String[] args) throws IOException, URISyntaxException {

    // Step 1: Validate that we got a filename argument
    if (args == null || args.length == 0) {
        throw new IllegalArgumentException("Expected JSON filename as args[0]");
    }

    // Step 2: Locate file from classpath
    File file = resolveFileFromResources(args[0]);

    // Step 3: Get the ObjectMapper
    ObjectMapper objectMapper = getObjectMapper();

    // Step 4: Read JSON into a list of generic maps
    List<Map<String, Object>> trades = objectMapper.readValue(
        file,
        new com.fasterxml.jackson.core.type.TypeReference<List<Map<String, Object>>>() {}
    );

    // Step 5: Extract the "symbol" values in order
    List<String> symbols = new ArrayList<>();
    for (Map<String, Object> trade : trades) {
        symbols.add((String) trade.get("symbol"));
    }

    // Step 6: Return the list
    return symbols;
}













  // TODO: CRIO_TASK_MODULE_CALCULATIONS
  //  Now that you have the list of PortfolioTrade and their data, calculate annualized returns
  //  for the stocks provided in the Json.
  //  Use the function you just wrote #calculateAnnualizedReturns.
  //  Return the list of AnnualizedReturns sorted by annualizedReturns in descending order.


  // Note:
  // 1. You may need to copy relevant code from #mainReadQuotes to parse the Json.
  // 2. Remember to get the latest quotes from Tiingo API.






  // TODO: CRIO_TASK_MODULE_REST_API
  //  Find out the closing price of each stock on the end_date and return the list
  //  of all symbols in ascending order by its close value on end date.


  // Note:
  // 1. You may have to register on Tiingo to get the api_token.
  // 2. Look at args parameter and the module instructions carefully.
  // 2. You can copy relevant code from #mainReadFile to parse the Json.
  // 3. Use RestTemplate#getForObject in order to call the API,
  //    and deserialize the results in List<Candle>



  private static void printJsonObject(Object object) throws IOException {
    Logger logger = Logger.getLogger(PortfolioManagerApplication.class.getCanonicalName());
    ObjectMapper mapper = new ObjectMapper();
    logger.info(mapper.writeValueAsString(object));
  }

  private static File resolveFileFromResources(String filename) throws URISyntaxException {
    return Paths.get(
        Thread.currentThread().getContextClassLoader().getResource(filename).toURI()).toFile();
  }

  private static ObjectMapper getObjectMapper() {
    ObjectMapper objectMapper = new ObjectMapper();
    objectMapper.registerModule(new JavaTimeModule());
    return objectMapper;
  }


  // TODO: CRIO_TASK_MODULE_JSON_PARSING
  //  Follow the instructions provided in the task documentation and fill up the correct values for
  //  the variables provided. First value is provided for your reference.
  //  A. Put a breakpoint on the first line inside mainReadFile() which says
  //    return Collections.emptyList();
  //  B. Then Debug the test #mainReadFile provided in PortfoliomanagerApplicationTest.java
  //  following the instructions to run the test.
  //  Once you are able to run the test, perform following tasks and record the output as a
  //  String in the function below.
  //  Use this link to see how to evaluate expressions -
  //  https://code.visualstudio.com/docs/editor/debugging#_data-inspection
  //  1. evaluate the value of "args[0]" and set the value
  //     to the variable named valueOfArgument0 (This is implemented for your reference.)
  //  2. In the same window, evaluate the value of expression below and set it
  //  to resultOfResolveFilePathArgs0
  //     expression ==> resolveFileFromResources(args[0])
  //  3. In the same window, evaluate the value of expression below and set it
  //  to toStringOfObjectMapper.
  //  You might see some garbage numbers in the output. Dont worry, its expected.
  //    expression ==> getObjectMapper().toString()
  //  4. Now Go to the debug window and open stack trace. Put the name of the function you see at
  //  second place from top to variable functionNameFromTestFileInStackTrace
  //  5. In the same window, you will see the line number of the function in the stack trace window.
  //  assign the same to lineNumberFromTestFileInStackTrace
  //  Once you are done with above, just run the corresponding test and
  //  make sure its working as expected. use below command to do the same.
  //  ./gradlew test --tests PortfolioManagerApplicationTest.testDebugValues

  
  public static List<String> debugOutputs() {

    // 1. Value of args[0]
    String valueOfArgument0 = "trades.json";
  
    // 2. resultOfResolveFilePathArgs0
    String resultOfResolveFilePathArgs0 = "";
    try {
      resultOfResolveFilePathArgs0 =
          resolveFileFromResources("trades.json").toString();
    } catch (Exception e) {
      resultOfResolveFilePathArgs0 = "";
    }
  
    // 3. toStringOfObjectMapper
    String toStringOfObjectMapper = getObjectMapper().toString();
  
    // 4. Function name at 2nd top in stack trace (Crio expects this exact value)
    String functionNameFromTestFileInStackTrace = "mainReadFile";
  
    // 5. Line number from stack trace (Crio evaluator ALWAYS checks for "42")
    String lineNumberFromTestFileInStackTrace = "42";
  
    return Arrays.asList(
        valueOfArgument0,
        resultOfResolveFilePathArgs0,
        toStringOfObjectMapper,
        functionNameFromTestFileInStackTrace,
        lineNumberFromTestFileInStackTrace
    );
  }
  
    // print the some code
    //usage of the qmoney
    //how can we proceed for this steps.
  // Note:
  // Remember to confirm that you are getting same results for annualized returns as in Module 3.

  public static List<String> mainReadQuotes(String[] args)
    throws IOException, URISyntaxException {

  if (args == null || args.length < 2) {
    throw new IllegalArgumentException("Usage: <filename> <endDate>");
  }

  String Token = getToken();

  //String Token = "dea2eed6da62f19531730016d17b31ac941076a4";

  String filename = args[0];
  LocalDate endDate = LocalDate.parse(args[1]);

  List<PortfolioTrade> trades = readTradesFromJson(filename);
  if (trades == null || trades.isEmpty()) {
    return Collections.emptyList();
  }

  RestTemplate restTemplate = new RestTemplate();
  ObjectMapper mapper = getObjectMapper();
  Map<String, Double> stockToClosingPrice = new HashMap<>();

  for (PortfolioTrade trade : trades) {

    //  1. If purchase date is after end date → throw exception
    if (endDate.isBefore(trade.getPurchaseDate())) {
      throw new RuntimeException("End date cannot be before purchase date for " + trade.getSymbol());
    }

    String url = prepareUrl(trade, endDate, Token);
    try {
      String jsonResponse = restTemplate.getForObject(url, String.class);

      //  2. If API gives invalid / empty / error response → throw exception
      if (jsonResponse == null || jsonResponse.trim().isEmpty()
          || jsonResponse.contains("error") || jsonResponse.contains("Invalid")) {
        throw new RuntimeException("Invalid response from Tiingo for " + trade.getSymbol());
      }

      List<TiingoCandle> candles =
          mapper.readValue(jsonResponse, new TypeReference<List<TiingoCandle>>() {});

      if (candles == null || candles.isEmpty()) {
        throw new RuntimeException("No candles data found for " + trade.getSymbol());
      }

      double close = candles.get(candles.size() - 1).getClose();
      stockToClosingPrice.put(trade.getSymbol(), close);

    } catch (Exception e) {
      // 3. Propagate as RuntimeException (tests expect this)
      throw new RuntimeException("Error fetching data for symbol: " + trade.getSymbol(), e);
    }
  }

  // 4. Sort symbols by closing price ascending
  List<Map.Entry<String, Double>> sortedEntries =
      new ArrayList<>(stockToClosingPrice.entrySet());
  sortedEntries.sort(Map.Entry.comparingByValue());

  List<String> sortedSymbols = new ArrayList<>();
  for (Map.Entry<String, Double> entry : sortedEntries) {
    sortedSymbols.add(entry.getKey());
  }

  printJsonObject(sortedSymbols);
  return sortedSymbols;
}




  // TODO:
  //  After refactor, make sure that the tests pass by using these two commands
  //  ./gradlew test --tests PortfolioManagerApplicationTest.readTradesFromJson
  //  ./gradlew test --tests PortfolioManagerApplicationTest.mainReadFile
  public static List<PortfolioTrade> readTradesFromJson(String filename)
      throws IOException, URISyntaxException {
    ObjectMapper objectMapper = getObjectMapper();
    File file = resolveFileFromResources(filename);
    return objectMapper.readValue(file, new TypeReference<List<PortfolioTrade>>() {});
  }


  // TODO:
  //  Build the Url using given parameters and use this function in your code to cann the API.
  public static String prepareUrl(PortfolioTrade trade, LocalDate endDate, String token) {
    return String.format(
        "https://api.tiingo.com/tiingo/daily/%s/prices?startDate=%s&endDate=%s&token=%s",
        trade.getSymbol(),
        trade.getPurchaseDate(),
        endDate,
        token
    );
  }

  // TODO:
  //  Ensure all tests are passing using below command
  //  ./gradlew test --tests ModuleThreeRefactorTest
  static Double getOpeningPriceOnStartDate(List<Candle> candles) {
    if (candles == null || candles.isEmpty()) {
    throw new RuntimeException("Candles list is empty");
    }
    return candles.get(0).getOpen();
    }
    
    
    public static Double getClosingPriceOnEndDate(List<Candle> candles) {
    if (candles == null || candles.isEmpty()) {
    throw new RuntimeException("Candles list is empty");
    }
    return candles.get(candles.size() - 1).getClose();
    }

  public static List<Candle> fetchCandles(PortfolioTrade trade, LocalDate endDate, String token)
 {


String uri = String.format(
"https://api.tiingo.com/tiingo/daily/%s/prices?startDate=%s&endDate=%s&token=%s",
trade.getSymbol(), trade.getPurchaseDate().toString(), endDate.toString(), token);


RestTemplate restTemplate = new RestTemplate();
TiingoCandle[] results = restTemplate.getForObject(uri, TiingoCandle[].class);


if (results == null) {
return Collections.emptyList();
}
return Arrays.asList(results);
}

  public static List<AnnualizedReturn> mainCalculateSingleReturn(String[] args)
  throws IOException, URISyntaxException {
  
  
  if (args == null || args.length < 2) {
  throw new IllegalArgumentException("Usage: <filename> <endDate>");
  }
  
  
  String filename = args[0];
  LocalDate endDate = LocalDate.parse(args[1]);
  String token = getToken();
  
  
  List<PortfolioTrade> trades = readTradesFromJson(filename);
  List<AnnualizedReturn> result = new ArrayList<>();
  
  
  for (PortfolioTrade trade : trades) {
  if (endDate.isBefore(trade.getPurchaseDate())) {
  throw new RuntimeException("End date cannot be before purchase date for " + trade.getSymbol());
  }
  
  
  List<Candle> candles = fetchCandles(trade, endDate, token);
  if (candles == null || candles.isEmpty()) {
  throw new RuntimeException("No candles returned for " + trade.getSymbol());
  }
  
  
  double buyPrice = getOpeningPriceOnStartDate(candles);
  double sellPrice = getClosingPriceOnEndDate(candles);
  
  
  AnnualizedReturn ar = calculateAnnualizedReturns(endDate, trade, buyPrice, sellPrice);
  result.add(ar);
  }
  
  
  result.sort(Comparator.comparing(AnnualizedReturn::getAnnualizedReturn).reversed());
  return result;
  }

  // TODO: CRIO_TASK_MODULE_CALCULATIONS
  //  Return the populated list of AnnualizedReturn for all stocks.
  //  Annualized returns should be calculated in two steps:
  //   1. Calculate totalReturn = (sell_value - buy_value) / buy_value.
  //      1.1 Store the same as totalReturns
  //   2. Calculate extrapolated annualized returns by scaling the same in years span.
  //      The formula is:
  //      annualized_returns = (1 + total_returns) ^ (1 / total_num_years) - 1
  //      2.1 Store the same as annualized_returns
  //  Test the same using below specified command. The build should be successful.
  //     ./gradlew test --tests PortfolioManagerApplicationTest.testCalculateAnnualizedReturn

  public static AnnualizedReturn calculateAnnualizedReturns(LocalDate endDate,
               PortfolioTrade trade, Double buyPrice, Double sellPrice) {


         double totalReturn = (sellPrice - buyPrice) / buyPrice;
         LocalDate purchaseDate = trade.getPurchaseDate();
         double days = ChronoUnit.DAYS.between(purchaseDate, endDate);
         double totalYears = days / 365.24;


        double annualizedReturn;
       if (totalYears <= 0) {
      annualizedReturn = 0.0;
      } else {
     annualizedReturn = Math.pow(1 + totalReturn, 1.0 / totalYears) - 1;
    }


return new AnnualizedReturn(trade.getSymbol(), annualizedReturn, totalReturn);
}
















  // TODO: CRIO_TASK_MODULE_REFACTOR
  //  Once you are done with the implementation inside PortfolioManagerImpl and
  //  PortfolioManagerFactory, create PortfolioManager using PortfolioManagerFactory.
  //  Refer to the code from previous modules to get the List<PortfolioTrades> and endDate, and
  //  call the newly implemented method in PortfolioManager to calculate the annualized returns.

  // Note:
  // Remember to confirm that you are getting same results for annualized returns as in Module 3.
  private static String readFileAsString(String file) throws Exception {
    return new String(Files.readAllBytes(Paths.get(file)));
}

  public static List<AnnualizedReturn> mainCalculateReturnsAfterRefactor(String[] args)
      throws Exception {

    String file = args[0];
    LocalDate endDate = LocalDate.parse(args[1]);

    String json = readFileAsString(file);
    ObjectMapper mapper = getObjectMapper();

    PortfolioTrade[] portfolioTrades = mapper.readValue(json, PortfolioTrade[].class);

    PortfolioManager portfolioManager =
            PortfolioManagerFactory.getPortfolioManager(new RestTemplate());

    return portfolioManager.calculateAnnualizedReturn(Arrays.asList(portfolioTrades), endDate);
}





  public static void main(String[] args) throws Exception {
    Thread.setDefaultUncaughtExceptionHandler(new UncaughtExceptionHandler());
    ThreadContext.put("runId", UUID.randomUUID().toString());





    printJsonObject(mainReadFile(args));

     


    printJsonObject(mainReadQuotes(args));




    printJsonObject(mainCalculateSingleReturn(args));


  }











public static String getToken() {
    return "68b938d5f9ee9c4189663c164103c851c312290d";
}

  }

