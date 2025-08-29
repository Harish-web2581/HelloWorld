package com.hjproject.helloworld;

import java.time.LocalDateTime;
import java.util.*;

public class HelloWorld {
  public static void main(String[] args) {

    WorldCreationLogic worldCreationLogic = new WorldCreationLogic();
    InterviewQuestions interviewQuestions = new InterviewQuestions();
    //DBUpdateScript dbUpdateScript = new DBUpdateScript();

    /*
     * String x8 = "Hello";
     * String[] splitX8 = x8.split("[.]");
     * System.out.println(splitX8.length);
     * String x8_1 = splitX8[0];
     * System.out.println("x8:" + x8_1);
     * creationLogic.testTime();
     * 
     * Map<String, Integer> x9 = new HashMap<String, Integer>();
     * 
     * x9.put("TotalCount", 9000);
     * x9.put("Completed", 8900);
     * x9.put("Pending", 100);
     * 
     * List<Task<String>> x10 = new ArrayList<>();
     * 
     * Task<String> t_x1 = new Task<>();
     * t_x1.setNameX("Hi");
     * t_x1.setTaskDetails("x8_1");
     * 
     * Task<String> t_x2 = new Task<>();
     * t_x2.setNameX("Hello");
     * t_x2.setTaskDetails("x8_1");
     * 
     * x10.add(t_x2);
     * x10.add(t_x1);
     * 
     * People people = new People();
     * people.setXCount(x9);
     * people.setCountryPeople(x10);
     * 
     * try {
     * ObjectMapper mapper = new ObjectMapper();
     * String convertedJson = mapper.writeValueAsString(people);
     * System.out.println(convertedJson);
     * } catch (Exception e) {
     * e.printStackTrace();
     * }
     */

    /*
     * Map<String, Integer> x3 = new HashMap<String, Integer>();
     * x3.put(null, 3);
     * x3.put("23", 45);
     * x3.keySet().stream().forEach(x -> {
     * System.out.println(Objects.isNull(x) ? "NULL" : x.toString());
     * });
     */

    /*
     * List<String> xe = new ArrayList<String>();
     * xe.add("ACTIVE");
     * xe.add("INACTIVE");
     * 
     * String xw = "INACTIVE";
     * if (xe.contains(xw)) {
     * System.out.println("True");
     * }
     */
    // worldCreationLogic.sortSet();
    // dbUpdateScript.inactiveDetails();
    // dbUpdateScript.inactivateItemAndProduct();
    // dbUpdateScript.getUpdateQuery();
    // dbUpdateScript.getProductUpdateQuery();

    // worldCreationLogic.testByte();
    // worldCreationLogic.count();

    // System.out.println(LivingBeing.values()[1]);
    // worldCreationLogic.testNullMap();
    // dbUpdateScript.createSizeInsertQuery();
    // dbUpdateScript.updateConsumerCode();
    // dbUpdateScript.checkAndCreateSizeAvailable();

    // String s = "eettttt3466666666666666";
    // String str = "eer_iir_+ e";
    // String xStr = str.replaceAll("[-+_^ ]*", "");
    // System.out.println(xStr);

    // dbUpdateScript.insertQueryForSizes();

    /*
     * Set<Size> sizeSet = new HashSet<>();
     * 
     * Size s1 = Size.builder().id(1L).name("20S").build();
     * Size s2 = Size.builder().id(2L).name("21S").build();
     * Size s3 = Size.builder().id(3L).name("22S").build();
     * Size s4 = Size.builder().id(1L).name("22R").build();
     * Size s5 = Size.builder().id(2L).name("20").build();
     * Size s6 = Size.builder().id(3L).name("22").build();
     * Size s7 = Size.builder().id(1L).name("20T").build();
     * Size s8 = Size.builder().id(2L).name("22T").build();
     * Size s9 = Size.builder().id(3L).name("26").build();
     * 
     * sizeSet.add(s1);
     * sizeSet.add(s2);
     * sizeSet.add(s3);
     * sizeSet.add(s4);
     * sizeSet.add(s5);
     * sizeSet.add(s6);
     * sizeSet.add(s7);
     * sizeSet.add(s8);
     * sizeSet.add(s9);
     * 
     * sizeSet.stream().map(s -> s.getName()).forEach(System.out::println);
     * 
     * System.out.println(
     * "---------------------------------------------------------------------");
     * List<Size> sizes = new ArrayList<>(sizeSet);
     * 
     * sizes = sizes.stream().sorted(Comparator.comparing(s ->
     * s.getName())).collect(Collectors.toList());
     * 
     * sizes.stream().forEach(System.out::println);
     */

    // Map<String, Set<Size>> sizesMap = sizeSet.stream()
    // .collect(Collectors.groupingBy(Size::getName, Collectors.toSet()));

    // dbUpdateScript.getConsumerMeasurementReport();

    /*
     * Map<String, String> x3 = new HashMap<>();
     * x3.put("Name", "Harish");
     * x3.put("Role", "CE");
     * x3.put("Position", "Developer");
     * 
     * String res = x3.get("Star");
     * System.out.println(res);
     */

    /*
     * Set<String> stringList = new HashSet<>();
     * stringList.add("24T");
     * stringList.add("24R");
     * stringList.add("24S");
     * stringList.add("24");
     * stringList.add("22T");
     * stringList.add("22R");
     * stringList.add("22S");
     * stringList.add("22");
     * stringList.add("23");
     * 
     * stringList.stream().forEach(System.out::println);
     * System.out.println("-------------------------------------------------------")
     * ;
     * List<String> strList = new ArrayList<String>(stringList);
     * 
     * strList.stream().sorted().forEach(System.out::println);
     */

    // worldCreationLogic.fileWriterLogic();

    // worldCreationLogic.convertToLocalDate();
    // worldCreationLogic.stringFunction();
    // dbUpdateScript.alterItemCodeName();

    // worldCreationLogic.stringFun2();

    // worldCreationLogic.pdfConverter();
    // String x3 = WorldCreationLogic.tuneCodeLength("102", 6, 1);
    // System.out.println(x3);
    // WorldCreationLogic.genZxingQRCodeBase64("Harish Joshy");
    // worldCreationLogic.parseQRCode();

    // worldCreationLogic.testMap();
    // worldCreationLogic.stringFunctionNew();

    // LocalDateTime dateTime = LocalDateTime.now();
    // String dateString = dateTime.toString().replace("T", " ");
    // System.out.println(dateString);

    // List<String> stackExample = new Stack<>();
    // stackExample.add("dateString");
    // stackExample.add("dateString1");
    // stackExample.add("dateString2");

    // stackExample.stream().forEach(System.out::println);

    // worldCreationLogic.logicTest();

    // worldCreationLogic.convertMilisecondtoDate(Long.valueOf(1687215243));
    // worldCreationLogic.compareString("Harish K");
    // double x = 452;
    // double y = 457;
    // double z = (y / x) * 100;

    // System.out.println(z);

    // int x[] = { 1, 2, 3, 4, 6, 8, 8, 9 };

    // Map<Integer, List<Integer>> result = new HashMap<>();
    // int seq = 1;
    // for (int i = 0; i < x.length; i++) {

    // if (i == 0) {
    // List<Integer> xi = new ArrayList<>();
    // xi.add(x[i]);
    // result.put(seq, xi);
    // } else {
    // // check to increase seq or not
    // int checkVal = x[i] - x[i - 1];
    // if (checkVal > 1) {
    // seq = seq + 1;
    // }
    // result.computeIfAbsent(seq, k -> new ArrayList<>()).add(x[i]);
    // }

    // }

    // for (Integer k : result.keySet()) {
    // System.out.println(result.get(k));
    // System.out.println("_____________");
    // }

    // dbUpdateScript.createRestrictedAccessInsertQuery();
    // System.out.print(100 + 100 + "Left ");
    // System.out.print("Right" + 100 + 100);
    // worldCreationLogic.toLongLat();
    // worldCreationLogic.formJson();

    // *****Interview Questions******
    // worldCreationLogic.getStringPalindrome();
    // worldCreationLogic.getLetterCount();

    // worldCreationLogic.interviewTest();
    // ****End******

    //worldCreationLogic.testList();

    //Interview Questions
    int res = interviewQuestions.findIndex(new int[] {1, 2, 3, 4, 6, 4, 3, 2, 1});
    int[] sortedArr = interviewQuestions.sortArray(new int[] {1,2,3,4,6,7,9,8});
    System.out.println("Result element at:" + res);
    System.out.println("Sorted array:" + Arrays.toString(sortedArr));

  }
}