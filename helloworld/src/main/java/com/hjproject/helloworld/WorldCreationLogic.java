package com.hjproject.helloworld;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.math.*;
import java.util.*;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.mail.internet.MimeMessage;

import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import java.net.InetAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;

import java.time.*;
import java.time.format.DateTimeFormatter;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.regex.*;

public class WorldCreationLogic {

  public void earthImplementation() {

    Earth e1 = new Earth();
    Set<String> stringSet = new HashSet<>();
    stringSet.add("Human");
    stringSet.add("Animal");
    stringSet.add("Birds");
    People p = new People();
    p.setName("American");
    p.setCount("22222222");
    e1.setId(1);
    e1.setCreatuer("Human");
    e1.setType("American");
    e1.setCountry("United_State");
    e1.setStringSet(stringSet);

    Earth e2 = new Earth();
    Set<String> stringSet1 = new HashSet<>();
    stringSet1.add("Human1");
    stringSet1.add("Animal1");
    stringSet1.add("Birds1");
    People p1 = new People();
    p1.setName("American");
    p1.setCount("22222222");
    e2.setId(2);
    e2.setCreatuer("Human");
    e2.setType("American");
    e2.setCountry("America");
    e2.setStringSet(stringSet1);
    e2.setPeople(p1);

    Earth e3 = new Earth();
    e3.setId(3);
    e3.setCreatuer("Human");
    e3.setType("American");
    e3.setCountry("America");
    e3.setStringSet(stringSet1);
    e3.setPeople(p1);

    List<Earth> earthList = new ArrayList<>();
    earthList.add(e1);
    earthList.add(e2);

    Earth e4 = new Earth();
    e4.setSuperClassName("Harish J");
  }

  public static double distance(double lat1,
      double lat2, double lon1,
      double lon2) {

    // The math module contains a function
    // named toRadians which converts from
    // degrees to radians.
    lon1 = Math.toRadians(lon1);
    lon2 = Math.toRadians(lon2);
    lat1 = Math.toRadians(lat1);
    lat2 = Math.toRadians(lat2);

    // Haversine formula
    double dlon = lon2 - lon1;
    double dlat = lat2 - lat1;
    double a = Math.pow(Math.sin(dlat / 2), 2)
        + Math.cos(lat1) * Math.cos(lat2)
            * Math.pow(Math.sin(dlon / 2), 2);

    double c = 2 * Math.asin(Math.sqrt(a));

    // Radius of earth in kilometers. Use 3956
    // for miles
    double r = 6371;

    // calculate the result
    return (c * r);
  }

  public static void testSizeList() {
    List<Size> mappedSizeList = new ArrayList<>();
    List<Size> unmappedSizeList = new ArrayList<>();

    Size mappedSize1 = new Size();
    mappedSize1.setId(1l);
    mappedSize1.setName("36");
    mappedSizeList.add(mappedSize1);

    Size mappedSize2 = new Size();
    mappedSize2.setId(2l);
    mappedSize2.setName("26");
    mappedSizeList.add(mappedSize2);

    Size mappedSize3 = new Size();
    mappedSize3.setId(3l);
    mappedSize3.setName("46");
    mappedSizeList.add(mappedSize3);

    Size mappedSize4 = new Size();
    mappedSize4.setId(4l);
    mappedSize4.setName("56");
    mappedSizeList.add(mappedSize4);

    Size unmappedSize1 = new Size();
    unmappedSize1.setId(2l);
    unmappedSize1.setName("26");
    unmappedSizeList.add(unmappedSize1);

    Size unmappedSize2 = new Size();
    unmappedSize2.setId(3l);
    unmappedSize2.setName("46");
    unmappedSizeList.add(unmappedSize2);

    List<Size> notInUnMappedlist = new ArrayList<>();

    notInUnMappedlist = mappedSizeList.stream()
        .filter(s -> unmappedSizeList.stream().noneMatch(b -> b.getId().equals(s.getId())))
        .collect(Collectors.toList());

    notInUnMappedlist.stream().forEach(e -> {
      System.out.println(e.getName());
    });

  }

  public static void dbOperations() {
    try {
      File dbTables = new File("C://Users/Harish/Desktop/trail_Dev.txt");
      File deleteScript = new File("C://Users/Harish/Desktop/DeleteFiles.txt");
      Scanner dbTablesReader = new Scanner(dbTables);
      Scanner deleteScriptReader = new Scanner(deleteScript);
      List<String> dbTableData = new ArrayList<String>();
      List<String> deleteScriptData = new ArrayList<>();

      while (dbTablesReader.hasNextLine()) {
        String data = dbTablesReader.nextLine();
        dbTableData.add(data.trim());
      }
      while (deleteScriptReader.hasNextLine()) {
        String data = deleteScriptReader.nextLine();
        deleteScriptData.add(data.trim());
      }
      List<String> oddData = new ArrayList<String>();
      for (String c : dbTableData) {
        Boolean matchx = deleteScriptData.stream().noneMatch(x -> x.equalsIgnoreCase(c));
        if (matchx) {
          oddData.add(c);
        }
      }

      System.out.println("--------------------------------------------------------------------------------");
      System.out.println("Total tables :" + oddData.size());
      oddData.stream().forEach(oddDatum -> System.out.println(oddDatum));
      System.out.println("--------------------------------------------------------------------------------");
      dbTablesReader.close();
      deleteScriptReader.close();

    } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
  }

  private static SuperModel getSuperModel(Object object) {
    try {
      if (SuperModel.class.isAssignableFrom(object.getClass())) {
        SuperModel superModel = (SuperModel) object;
        System.out.println("Owner " + superModel.getSuperClassName());
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return null;
  }

  public void testTime() {

    LocalDateTime timeX = LocalDateTime.parse("2022-06-15T15:32:32");
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:m a");
    System.out.println(timeX.format(formatter));
  }

  public <T> void mapObjectToJson(T object) {
    try {
      ObjectMapper mapper = new ObjectMapper();
      String convertedJson = mapper.writeValueAsString(object.getClass());
      System.out.println(convertedJson);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void createInsertQuery() {
    String data = "18A,18B,18C,18J,18K,18L,18R,18S,18T,18T1,18T2,18T3,18T4,20A,20B,20C,20J,20K,20L,20R,20S,20T,20T1,20T2,20T3,20T4,22A,22B,22C,22J,22K,22L,22R,22S,22T,22T1,22T2,22T3,22T4,24A,24B,24C,24J,24K,24L,24R,24T1,24T2,24T3,24T4,26A,26B,26C,26J,26K,26L,26R,26T1,26T2,26T3,26T4,28A,28B,28C,28J,28K,28L,28R,28T1,28T2,28T3,28T4,30A,30B,30C,30J,30K,30L,30R,30T1,30T2,30T3,30T4,32A,32B,32C,32J,32K,32L,32R,32T1,32T2,32T3,32T4,34A,34B,34C,34J,34K,34L,34R,34T1,34T2,34T3,34T4,36A,36B,36C,36J,36K,36L,36R,36T1,36T2,36T3,36T4,38A,38B,38C,38J,38K,38L,38R,38T1,38T2,38T3,38T4,40A,40B,40C,40J,40K,40L,40R,40T1,40T2,40T3,40T4,42A,42B,42C,42J,42K,42L,42R,42T1,42T2,42T3,42T4,44A,44B,44C,44J,44K,44L,44R,44T1,44T2,44T3,44T4,46A,46B,46C,46J,46K,46L,46R,46T1,46T2,46T3,46T4,48A,48B,48C,48J,48K,48L,48R,48T1,48T2,48T3,48T4";
    String[] datumArray = data.split(",");
    for (String datum : datumArray) {
      String query = "('" + datum + "','" + datum + "',NULL),";
      System.out.println(query);
    }
  }

  public void sortData() {
    List<String> dataLB = new ArrayList<String>();
    dataLB.add("34 Inches");
    dataLB.add("42 Inches");
    dataLB.add("35 Inches");
    dataLB.add("56 Inches");
    dataLB.add("20 Inches");
    dataLB.add("As per Dim");

    String dataLBStr = dataLB.stream().collect(Collectors.joining(","));
    System.out.println(dataLB);
    List<String> sortedLB = dataLB.stream().sorted().collect(Collectors.toList());

    sortedLB.stream().forEach(System.out::println);
  }

  public void fileOperation() {

    List<InputData> inputDataArray = new ArrayList<InputData>();
    try {
      File byteFile = new File("C://Users/Harish/Desktop/trail_Dev.txt");
      Scanner fileReader = new Scanner(byteFile);
      while (fileReader.hasNextLine()) {
        InputData inputData = new InputData();
        String data = fileReader.nextLine();
        String[] dataArray = data.split("*");
        inputData.setSilhoutteCode(dataArray[0]);
        inputData.setDesignCode(dataArray[1]);
        inputData.setProductCode(dataArray[2]);
        inputData.setType(dataArray[3]);
        inputDataArray.add(inputData);
      }
      fileReader.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void convertToLocalDate() {
    LocalDate ld = LocalDate.now();
    LocalDateTime sldt = ld.atStartOfDay();
    LocalDateTime eldt = ld.atTime(LocalTime.MIN);

    LocalTime lt = LocalDateTime.now().toLocalTime();
    System.out.println("sldt ->" + sldt);
    System.out.println("eldt ->" + eldt);
    System.out.println("ldtFrom ->" + lt);

  }

  public void sortSet() {
    Set<String> set = new LinkedHashSet<String>();
    set.add("Hello");
    set.add("Hi");
    set.add("Jim");
    set.add(null);
    set.add("Jack");

    set.stream().forEach(System.out::println);
  }

  public void testByte() {
    Byte b = 0;

    String s = b.toString();
    Boolean bo = Boolean.parseBoolean(s);
    System.out.println(s + "," + bo);

  }

  public void count() {
    String x87 = "S.NO,LEAD/CUSTOMER_NAME,SAMPLE_REQUEST_CODE,REQUEST_TYPE," +
        "SAMPLE_ORDER_DATE,CONSUMER_CATEGORY,PRODUCT_LINE,PRODUCT_CATEGORY,STYLE_CODE,DESIGN_CODE,PRODUCT_CODE,FABRIC_CODE,"
        +
        "GENDER,CLASS,SAMPLE_COUNT,SIZE,PREFERRED_COLOR,PHYSICAL_REF_AVAL,SAMPLE_TYPE,EQUIVALENT_COMPANY_FABRIC," +
        "EXPECTED_DATE,PHYSICAL/DIGITAL_SAMPLE,SALES_PERSON,EXPECTED_DATE_OF_SAMPLE_ARRIVAL,STATUS," +
        "EXPECTED_DATE_OF_DISPATCH,DELIVERY_TO,DELIVERY_PERSON_NAME,DELIVERY_PERSON_PHONE_NUMBER,REMARK";

    String[] x87arr = x87.split(",");
    System.out.println(x87arr.length);
  }

  public Boolean divisionValidation(BigDecimal val1, BigDecimal val2) {
    if (val1 == null || val2 == null) {
      return false;
    } else
      return val1.compareTo(BigDecimal.ZERO) > 0 && val2.compareTo(BigDecimal.ZERO) > 0;
  }

  public void testNullMap() {
    Map<BigDecimal, Size> hashMap = new HashMap<BigDecimal, Size>();
    Size s1 = Size.builder().id(1L).name("1X").sizeCountValue(null).build();
    Size s2 = Size.builder().id(2L).name("2X").sizeCountValue(null).build();
    Size s3 = Size.builder().id(3L).name("3X").sizeCountValue(BigDecimal.valueOf(909)).build();
    Size s4 = Size.builder().id(4L).name("4X").sizeCountValue(BigDecimal.valueOf(929)).build();
    Size s5 = Size.builder().id(5L).name("5X").sizeCountValue(null).build();

    List<Size> sList = new ArrayList<>();
    sList.add(s1);
    sList.add(s2);
    sList.add(s3);
    sList.add(s4);
    sList.add(s5);

    Map<BigDecimal, List<Size>> sMap = sList.stream().filter(s -> nonNull(s.getSizeCountValue()))
        .collect(Collectors.groupingBy(Size::getSizeCountValue));
    sMap.keySet().stream().forEach(System.out::println);
  }

  public void testToMapFunction() {
    Size s1 = Size.builder().id(1L).name("1X").sizeCountValue(null).build();
    Size s2 = Size.builder().id(2L).name("2X").sizeCountValue(null).build();

    AttributeDtl at1 = AttributeDtl.builder().id(1L).size(s1).build();
    AttributeDtl at2 = AttributeDtl.builder().id(2L).size(s1).build();
    AttributeDtl at3 = AttributeDtl.builder().id(3L).size(s1).build();
    AttributeDtl at4 = AttributeDtl.builder().id(4L).size(s2).build();
    AttributeDtl at5 = AttributeDtl.builder().id(5L).size(s2).build();

    List<AttributeDtl> atList = new ArrayList<AttributeDtl>();
    atList.add(at1);
    atList.add(at2);
    atList.add(at3);
    atList.add(at4);
    atList.add(at5);

    Map<Long, Size> atMap = atList.stream().collect(Collectors.toMap(p -> p.getId(), p -> p.getSize()));
    System.out.println(atMap);
  }

  public void testSizeMap() {
    Size s1 = Size.builder().id(1L).name("1X").sizeCountValue(BigDecimal.valueOf(1989)).build();
    Size s2 = Size.builder().id(2L).name("2X").sizeCountValue(BigDecimal.valueOf(1000)).build();
    Size s3 = Size.builder().id(3L).name("3X").sizeCountValue(BigDecimal.valueOf(909)).build();
    Size s4 = Size.builder().id(4L).name("4X").sizeCountValue(BigDecimal.valueOf(909)).build();
    Size s5 = Size.builder().id(5L).name("5X").sizeCountValue(BigDecimal.valueOf(909)).build();

    List<Size> sList = new ArrayList<>();
    sList.add(s1);
    sList.add(s2);
    sList.add(s3);
    sList.add(s4);
    sList.add(s5);

    Map<BigDecimal, List<String>> sMap = sList.stream()
        .collect(
            Collectors.groupingBy(Size::getSizeCountValue, Collectors.mapping(Size::getName, Collectors.toList())));

    System.out.println(sMap);

  }

  public void fileWriterLogic() {
    try {
      File file = new File("Test.txt");
      FileWriter output = new FileWriter(file);
      String data = "Hi Harish test success.";
      output.write(data);
      output.close();

    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void dateOperation() {
    LocalDate startDate = LocalDate.parse("3023-03-29");
    LocalDate endDate = LocalDate.parse("3023-04-06");

    while ((startDate.isBefore(endDate)) || startDate.isEqual(endDate)) {
      System.out.println("Date: " + startDate + ", " + startDate.getDayOfWeek().name());
      startDate = startDate.plusDays(1);
    }
    /*
     * do {
     * System.out.println("Date: " + startDate);
     * startDate = startDate.plusDays(1);
     * } while ((startDate.isBefore(endDate)));
     */

  }

  public void stringFunction() {

    String str1 = "WG-BPS-Size-I-1";
    String str2 = "BPS_P_1-Size-0";

    List<String> xList = new ArrayList<>();
    xList.add(str2);
    xList.add(str1);

    for (String str : xList) {
      if (str.contains("BPS")) {
        System.out.println("Old :" + str);
        System.out.println("New :" + str.replace("BPS", "BPSS"));
      }
    }
  }

  public void stringFun2(String... messages) {
    if (nonNull(messages)) {

      System.out.println("its not null: Length:" + messages.length);
    } else {
      System.out.println("its null");
    }
  }

  public void pdfConverter() {
    try {
      String sourceDir = "C:/Users/Harish/Desktop/Riora/Report/Output/Quotation Report/Quotation_20_03_23_20.pdf"; // Pdf
                                                                                                                   // files
                                                                                                                   // are
                                                                                                                   // read
                                                                                                                   // from
                                                                                                                   // this
                                                                                                                   // folder
      String destinationDir = "C:/Users/Harish/Desktop/"; // converted images from pdf document are saved here

      File sourceFile = new File(sourceDir);
      File destinationFile = new File(destinationDir);
      if (!destinationFile.exists()) {
        destinationFile.mkdir();
        System.out.println("Folder Created -> " + destinationFile.getAbsolutePath());
      }
      if (sourceFile.exists()) {
        System.out.println("Images copied to Folder: " + destinationFile.getName());
        PDDocument document = PDDocument.load(sourceDir);
        List<PDPage> list = document.getDocumentCatalog().getAllPages();
        System.out.println("Total files to be converted -> " + list.size());

        String fileName = sourceFile.getName().replace(".pdf", "");
        int pageNumber = 1;
        for (PDPage page : list) {
          BufferedImage image = page.convertToImage();
          File outputfile = new File(destinationDir + fileName + "_" + pageNumber + ".jpg");
          System.out.println("Image Created -> " + outputfile.getName());
          ImageIO.write(image, "jpg", outputfile);
          pageNumber++;
        }
        document.close();
        System.out.println("Converted Images are saved at -> " + destinationFile.getAbsolutePath());
      } else {
        System.err.println(sourceFile.getName() + " File not exists");
      }

    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public static String tuneCodeLength(String code, int tuneLength, int positionIndex) {
    String tunedCode = null;
    if (code.length() < tuneLength) {
      int zeroLength = tuneLength - code.length();
      String filledZeros = StringUtils.repeat("0", zeroLength);
      if (positionIndex == 1) {
        tunedCode = code + filledZeros;
      } else {
        tunedCode = filledZeros + code;
      }
    } else {
      tunedCode = code;
    }
    return tunedCode;
  }

  public static String genZxingQRCodeBase64(String qrCodeInput) {
    String base64String = null;
    try {
      Map<EncodeHintType, ErrorCorrectionLevel> hashMap = new HashMap<>();
      QRCodeWriter qrCodeWriter = new QRCodeWriter();
      BitMatrix bitMatrix = qrCodeWriter.encode(qrCodeInput, BarcodeFormat.QR_CODE, 200, 200, hashMap);
      ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
      MatrixToImageWriter.writeToStream(bitMatrix, "JPEG", outputStream);
      base64String = Base64.getEncoder().encodeToString(outputStream.toByteArray());
      outputStream.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
    System.out.println(base64String);
    return base64String;
  }

  public void parseQRCode() {
    try {
      // File file = new File("C://Users//Harish//Downloads//format12.prn");
      List<Map<String, String>> lookupVariableList = new ArrayList();

      Map<String, String> l1 = new HashMap<String, String>();
      l1.put("poreference", "P0_009223");
      l1.put("vendor", "V13");
      l1.put("size", "36");
      l1.put("product", "PL_P_57");
      l1.put("referenceno", "234324234324");
      lookupVariableList.add(l1);

      Map<String, String> l2 = new HashMap<>();
      l2.put("poreference", "P0_009224");
      l2.put("vendor", "V14");
      l2.put("size", "36T");
      l2.put("product", "PL_P_58");
      l2.put("referenceno", "2343242534324");
      lookupVariableList.add(l2);

      String s = new String(Files.readAllBytes(Paths.get("C://Users//Harish//Downloads//LASAARAA1.prn")));
      List<String> resultList = new ArrayList<>();
      for (Map<String, String> lookUpVariable : lookupVariableList) {
        Pattern p = Pattern.compile("\\(.*?\\)");
        Matcher m = p.matcher(s);
        StringBuffer result = new StringBuffer();
        while (m.find()) {
          String key = s.substring(m.start() + 1, m.end() - 1);
          String replacement = lookUpVariable.get(key);
          m.appendReplacement(result, Matcher.quoteReplacement(replacement));
        }
        m.appendTail(result);
        resultList.add(result.toString());
      }

      String resultRes = String.join("\n", resultList);
      System.out.println(resultRes);

      // while (m.find()) {
      // String key = template.substring(m.start() + 1, m.end() - 1);
      // System.out.println(key);
      // String replacement = lookupVariable.get(key);
      // m.appendReplacement(result, Matcher.quoteReplacement(replacement));
      // }
      // m.appendTail(result);
      // String re = result.toString();
      // String reX = re.concat("\n").concat(re);
      // System.out.println(reX);

      // File fileX = new File("C://Users//Harish//Downloads//LASAARAA1.prn");
      // FileWriter output = new FileWriter(fileX);
      // String data = re;
      // output.write(data);
      // output.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void testMap() {
    List<Map<String, String>> lookupVariableList = new ArrayList();

    Map<String, String> l1 = new HashMap<String, String>();
    l1.put("poreference", "P0_009223");
    l1.put("vendor", "V13");
    l1.put("size", "36");
    l1.put("product", "PL_P_57");
    l1.put("referenceno", "234324234324");
    lookupVariableList.add(l1);

    Map<String, String> l2 = new HashMap<>();
    l2.put("poreference", "P0_009224");
    l2.put("vendor", "V14");
    l2.put("size", "36T");
    l2.put("product", "PL_P_58");
    l2.put("referenceno", "2343242534324");
    lookupVariableList.add(l2);

    System.out.print("Size ------------" + lookupVariableList.size());

    Map<Integer, Map<String, String>> indexOddMap = new HashMap<>();

    for (Map<String, String> mapData : lookupVariableList) {
      if (lookupVariableList.indexOf(mapData) % 2 != 0) {
        Map<String, String> ivalue = new HashMap<>();
        for (String keyVar : mapData.keySet()) {
          String keyVarTem = keyVar.concat("1");
          ivalue.put(keyVarTem, mapData.get(keyVar));
        }
        indexOddMap.put(lookupVariableList.indexOf(mapData), ivalue);
      }
    }

    for (Integer index : indexOddMap.keySet()) {
      lookupVariableList.add(index, indexOddMap.get(index));
    }

    System.out.println(lookupVariableList);
  }

  public void stringFunctionNew() {
    String x = "Hi Harish!. This is for the test ! @ the park home by the cotts ";
    Map<String, Integer> charMap = new HashMap<>();
    for (int i = 0; i < x.length(); i++) {
      String iStr = String.valueOf(x.charAt(i));

      if (charMap.containsKey(iStr)) {
        charMap.computeIfPresent(iStr, (k, v) -> v + 1);
      } else {
        charMap.put(iStr, 1);
      }
    }

    for (String i : charMap.keySet()) {
      if (i.matches("[!@.]")) {
        System.out.println("String " + i + " count " + charMap.get(i));
      }
    }
  }

  private boolean validator() {
    return false;
  }

  public void logicTest() {

    validator();
    System.out.println("Validator returns false");

  }

  public void convertMilisecondtoDate(Long milisec) {
    Date date = new Date(milisec * 1000);
    System.out.println(date.toString());
  }

  public void compareString(String name) {
    String nameX = "Harish K";
    List<String> nameList = Arrays.asList(nameX);
    Boolean status = nameList.stream().filter(n -> n.trim().equalsIgnoreCase(name.replace(" ", ""))).findAny()
        .isPresent();
    System.out.println(name);
    System.out.println(status);
  }

  public void toLongLat() {
    String[] xStrings = { "76.6269865,12.2720381",
        "76.6269787,12.2720087",
        "76.6269728,12.2719844",
        "76.6269663,12.2719737",
        "76.6269586,12.2719457",
        "76.6269747,12.2719808",
        "76.6270151,12.2719324",
        "76.6270081,12.271981",
        "76.627024,12.2719909",
        "76.6270428,12.2719892",
        "76.6270564,12.2720017",
        "76.6269886,12.271939",
        "76.6268988,12.2719484",
        "76.6268984,12.2719653",
        "76.6268729,12.2719593",
        "76.6276691,12.2720561",
        "76.6286229,12.2719256",
        "76.6291053,12.2717847",
        "76.6298622,12.271126",
        "76.6301552,12.2707732",
        "76.6303305,12.2705879",
        "76.6308415,12.2700887",
        "76.6311505,12.2698478",
        "76.6316392,12.2692534",
        "76.6321369,12.2687761",
        "76.6323719,12.2685013",
        "76.6327855,12.2681809",
        "76.632967,12.2678262",
        "76.6327721,12.2666981",
        "76.6327637,12.2659925",
        "76.6327175,12.2654347",
        "76.6327862,12.265332",
        "76.6327527,12.2653668",
        "76.632761,12.2653677",
        "76.632685,12.2653422",
        "76.6326779,12.2653264",
        "76.6328772,12.2654053",
        "76.6338657,12.2658892",
        "76.6349711,12.2667545",
        "76.6356299,12.2673099",
        "76.6360247,12.2676773",
        "76.6360255,12.2672863",
        "76.6354472,12.2667661",
        "76.6349994,12.2652666",
        "76.6348704,12.2645797",
        "76.634796,12.2638274",
        "76.6355628,12.2638503",
        "76.6367109,12.2638532",
        "76.6378794,12.263696",
        "76.638555,12.2636167",
        "76.6396407,12.263669",
        "76.6399839,12.2634474",
        "76.6406765,12.2633679",
        "76.6418438,12.2631824",
        "76.6425111,12.2631342",
        "76.6432188,12.2630836",
        "76.6432736,12.2631414",
        "76.6430292,12.2631625",
        "76.6430082,12.2633067",
        "76.6430272,12.2632578",
        "76.6431709,12.2631515",
        "76.6431543,12.263139",
        "76.643178,12.263128",
        "76.6431823,12.2631327",
        "76.6431903,12.2631236",
        "76.643225,12.2631254",
        "76.6431944,12.2631453",
        "76.6431677,12.2631624",
        "76.6431587,12.2631658",
        "76.6431587,12.2631634",
        "76.6438412,12.2629604",
        "76.6437681,12.2629677",
        "76.6437958,12.2629955",
        "76.6438107,12.2630033" };
    List<String> lmString = Arrays.asList(xStrings);
    List<String> lmdString = lmString.stream().map(s -> s.trim()).collect(Collectors.toList());
    // System.out.print(lmdString.size());
    if (lmdString.size() > 300) {
      Map<Integer, List<String>> splitContainer = new HashMap<>();
      int key = 1;
      for (int i = 0; i < xStrings.length; i++) {
        if (i % 29 == 0) {
          key = key + 1;
        }
        splitContainer.computeIfAbsent(key, k -> new ArrayList<String>()).add(xStrings[i]);

      }

      if (splitContainer.size() > 0) {
        for (Integer splitKey : splitContainer.keySet()) {
          List<String> longLatsList = splitContainer.get(splitKey);
          String longLat = String.join(";", longLatsList);
          System.out.println("\n\n" + longLat + "\n");
        }
      }
    } else {
      String route = String.join(";", lmdString);
      System.out.println(route);
    }

    // System.out.print(lmdString.size());
    // List<String> strList = new ArrayList<>();
    // for (int i = 0; i <= 512; i++) {
    // strList.add(i, xStrings[i]);
    // }
    // System.out.print(route);
  }

  public void formJson() {
    try {
      File textFile = new File("C://Users/Harish Joshy/Downloads/testlocality.txt");
      Scanner textFileReader = new Scanner(textFile);
      List<String> localityList = new ArrayList<String>();

      while (textFileReader.hasNextLine()) {
        String lineFromFile = textFileReader.nextLine();
        String[] localityAndAddr = lineFromFile.split(",");
        // System.out.println(localityAndAddr[0].trim());

        String json = "{'name':'" + localityAndAddr[0].trim() + "'},";
        System.out.print(json);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void getStringPalindrome() {
    String s1 = "Malayalam";

    String[] s1arr = s1.split("");

    String tempRevStr = "";
    for (int i = s1arr.length - 1; i >= 0; i--) {
      tempRevStr = tempRevStr + s1arr[i];
    }

    String actualStr = s1.toLowerCase();
    String revStr = tempRevStr.toLowerCase();

    if (actualStr.equals(revStr)) {
      System.out.println("Input is an palindrom");
    } else {
      System.out.println("Input is not an palindrom");
    }
  }

  public void getLetterCount() {
    String inputString = "Lasaaraa";

    Map<String, Integer> letterCountMap = new HashMap<>();

    String computeStr = inputString.toUpperCase();

    String[] strArr = computeStr.split("");

    for (String s : strArr) {
      if (!letterCountMap.containsKey(s)) {
        letterCountMap.put(s, 1);
      } else {
        letterCountMap.computeIfPresent(s, (k, v) -> v + 1);
      }
      System.out.println(s + "-" + letterCountMap.get(s));
    }

    System.out.println("------------------------------------------");
    for (String sKey : letterCountMap.keySet()) {
      System.out.println(sKey + "-" + letterCountMap.get(sKey));
    }
  }

  public void interviewTest() {
    Integer num1 = 128;
    Integer num2 = 128;

    System.out.println(num1 == num2);

  }

  public void testList() {
    List<Integer> intList = new ArrayList<>();
    intList.add(567);
    intList.add(9843);
    intList.add(999);

    List<Integer> intList2 = new ArrayList<>();
    intList2.add(467);
    intList2.add(843);
    intList2.add(599);

    List<Integer> intList3 = new ArrayList<>();

    intList3.addAll(intList2);
    intList3.addAll(intList);

    for (Integer x : intList3) {
      System.out.println(x);
    }

  }

  
}