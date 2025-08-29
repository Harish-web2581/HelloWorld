package com.hjproject.helloworld;

import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

public class DBUpdateScript {

    Connection connection = ConnectionManager.getConnection();
    Connection connectionProd = ConnectionManager.getProdConnection();
    Connection connectionStockApp = ConnectionManager.getStockConnection();

    public List<InputData> getfileOperation() {

        List<InputData> inputDataArray = new ArrayList<InputData>();
        try {
            File byteFile = new File("C://Users/Harish/Desktop/Riora/Backup/inputData.txt");
            Scanner fileReader = new Scanner(byteFile);
            while (fileReader.hasNextLine()) {
                InputData inputData = new InputData();
                String data = fileReader.nextLine();
                String[] dataArray = data.split(",");
                System.out.println("Data inserting into class: " + dataArray[0] + "/" + dataArray[1] + "/"
                        + dataArray[2] + "/" + dataArray[3]);
                inputData.setSilhoutteCode(dataArray[0].trim());
                inputData.setDesignCode(dataArray[1].trim());
                inputData.setProductCode(dataArray[2].trim());
                inputData.setType(dataArray[3].trim());
                inputDataArray.add(inputData);
            }
            fileReader.close();
            return inputDataArray;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void inactiveDetails() {
        List<InputData> dataFile = new ArrayList<>();
        dataFile = getfileOperation();
        List<String> queryString = new ArrayList<>();

        try {
            System.out.println("------------------------------------------------------------------------------------");
            for (InputData data : dataFile) {
                String response = null;
                Statement st = connection.createStatement();
                if (data.getType().equals("SILHOUTTE")) {
                    ResultSet rs = st.executeQuery("SELECT * FROM product_silhoutte where silhoutte_style_code='"
                            + data.getSilhoutteCode() + "'"); // Execute query
                    while (rs.next()) {
                        Long silhoutteId = rs.getLong(1);
                        Statement st1 = connection.createStatement();
                        ResultSet rs1 = st1.executeQuery(
                                "SELECT * FROM product_design where PRODUCT_SILHOUTTE_ID=" + rs.getLong(1));
                        List<String> productDesignUpdateQuery = new ArrayList<>();
                        while (rs1.next()) {
                            String designUpdateQuery = getDesignUpdateQuery(rs1.getString("code"));
                            if (designUpdateQuery != null) {
                                productDesignUpdateQuery.add(designUpdateQuery);
                            }
                        }
                        String productDesignUpdateQueryStr = "";
                        if (!productDesignUpdateQuery.isEmpty()) {
                            productDesignUpdateQueryStr = String.join(";", productDesignUpdateQuery);
                            productDesignUpdateQueryStr = productDesignUpdateQueryStr + ";";
                        }
                        String productSilhouetteUpdate = "UPDATE product_silhoutte SET IS_ACTIVE=0 where id="
                                + silhoutteId + ";";
                        response = productDesignUpdateQueryStr + productSilhouetteUpdate;
                    }
                } else if (data.getType().equals("DESIGN")) {
                    response = getDesignUpdateQuery(data.getDesignCode());
                }
                // if (Objects.nonNull(response)) {
                System.out.println("Input:::" + data.getType() + "::" + "Query::::" + response);
                queryString.add(response);
                // }
            }
            System.out.println("------------------------------Data query filled---------------------");
            queryString.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    /* Ignored */}
            }
        }
    }

    private String getDesignUpdateQuery(String code) {
        String response = null;
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM product_design where code = '" + code + "'");
            if (rs.next()) {
                Long productDesignId = rs.getLong(1);
                ResultSet rs1 = st
                        .executeQuery("SELECT * FROM product where product_design_id = " + rs.getLong(1));
                List<String> productUpdateQuerys = new ArrayList<>();
                while (rs1.next()) {
                    String productUpdateQuery = null;
                    productUpdateQuery = getProductUpdateQuery(rs1.getString("code"));
                    if (productUpdateQuery != null) {
                        productUpdateQuerys.add(productUpdateQuery);
                    }
                }
                String productUpdateQueryStr = "";
                if (!productUpdateQuerys.isEmpty()) {
                    productUpdateQueryStr = String.join(";", productUpdateQuerys);
                    productUpdateQueryStr = productUpdateQueryStr + ";";
                }
                String productDesignUpdateQuery = "UPDATE product_design SET IS_ACTIVE=0 where id=" + productDesignId
                        + ";";
                response = productUpdateQueryStr + productDesignUpdateQuery;
            }
            return response;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String getProductUpdateQuery(String code) {
        String response = null;
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM product where code = '" + code + "'");
            if (rs.next()) {
                response = "UPDATE product set IS_ACTIVE=0 where id=" + rs.getLong(1) + ";";
            }
            return response;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void getUpdateQuery() {
        try {
            List<String> updateQueries = new ArrayList<String>();
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT is_main_fabric,id FROM `product_silhoutte_part`");
            while (rs.next()) {
                String newQuery = "UPDATE product_silhoutte_part SET is_main_fabric=" + rs.getInt(1) + " where id="
                        + rs.getInt(2) + ";";
                updateQueries.add(newQuery);
            }

            updateQueries.stream().forEach(System.out::println);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void getProductUpdateQuery() {
        try {
            List<String> updateQueries = new ArrayList<String>();
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT MAIN_PART_FABRIC_ID,id FROM `product`");
            while (rs.next()) {
                String newQuery = "UPDATE product SET MAIN_PART_FABRIC_ID=" + rs.getInt(1) + " where id="
                        + rs.getInt(2) + ";";
                updateQueries.add(newQuery);
            }

            updateQueries.stream().forEach(System.out::println);

        } catch (Exception e) {

        }

    }

    public void inactivateItemAndProduct() {
        String itemCodesStr = "SHO-CL-I-1,SHO-CL-I-2,SHO-CL-I-3,SHO-FS-I-12,SHO-FS-I-13,SHO-FS-I-14,SHO-FS-I-15,SHO-FS-I-16";
        String[] itemCodeArr = itemCodesStr.split(",");
        List<String> response = new ArrayList<>();
        try {
            for (String itemCodeRaw : itemCodeArr) {
                String itemCode = itemCodeRaw.trim();
                String itemProductUpdateQuery = null;
                Statement st = connection.createStatement();
                Statement st1 = connection.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM `item` WHERE CODE='" + itemCode + "'");
                while (rs.next()) {
                    ResultSet rs1 = st1.executeQuery("SELECT * FROM product where item_id = " + rs.getInt(1));
                    List<String> productUpdateQueries = new ArrayList<>();
                    while (rs1.next()) {
                        String productUpdateQuery = "UPDATE product set IS_ACTIVE=0 where id=" + rs1.getLong(1) + ";";
                        productUpdateQueries.add(productUpdateQuery);
                    }
                    String itemUpdateQuery = "UPDATE item set IS_ACTIVE=0 where id=" + rs.getInt(1) + ";";
                    String joinedProductUpdateQuery = String.join(";", productUpdateQueries);
                    itemProductUpdateQuery = joinedProductUpdateQuery.concat(itemUpdateQuery);
                    response.add(itemProductUpdateQuery);
                }
            }
            System.out.println(
                    "//---------------------------Data filled Query to Execute--------------------------------------//");
            response.stream().forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    /* Ignored */}
            }
        }
    }

    public void updateConsumerCode() {
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT c.id, o.organization_code FROM consumer c INNER JOIN ORGANIZATION o ON o.organization_id=c.organization_id");
            Map<String, List<Long>> organizationConsumerMap = new HashMap<String, List<Long>>();
            while (rs.next()) {
                organizationConsumerMap.computeIfAbsent(rs.getString(2), k -> new ArrayList<>()).add(rs.getLong(1));
            }
            int codeValue = 0;
            for (String organizationCode : organizationConsumerMap.keySet()) {
                // System.out.println("Organization code: " + organizationCode + "." +
                // "Total consumers :" + organizationConsumerMap.get(organizationCode).size());

                for (int i = 0; i < organizationConsumerMap.get(organizationCode).size(); i++) {
                    codeValue = codeValue + 1;
                    if (Objects.isNull(organizationCode) || organizationCode.equalsIgnoreCase("null")) {
                        System.out.println("UPDATE consumer SET CONSUMER_CODE='C_" + codeValue + "' WHERE id="
                                + organizationConsumerMap.get(organizationCode).get(i) + ";");
                    } else {
                        System.out.println(
                                "UPDATE consumer SET CONSUMER_CODE='" + organizationCode + "_C_" + codeValue
                                        + "' WHERE id=" + organizationConsumerMap.get(organizationCode).get(i) + ";");
                    }
                }
            }
            System.out.println("UPDATE `consumer_code_sequence` SET next_val=" + (codeValue + 1) + ";");
            System.out.println(
                    "----------------------------Don't forget to update customer generator value----------------------------------");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    /* Ignored */}
            }
        }
    }

    public void checkAndCreateSizeAvailable() {
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT code as Code FROM size");
            List<String> preProdSizeCode = new ArrayList<String>();
            while (rs.next()) {
                preProdSizeCode.add(rs.getString("Code"));
            }
            Statement st1 = connectionProd.createStatement();
            ResultSet rs1 = st1.executeQuery("SELECT code as Code FROM size");
            List<String> prodSizeCode = new ArrayList<String>();
            while (rs1.next()) {
                prodSizeCode.add(rs1.getString("Code"));
            }

            List<String> qureyList = new ArrayList<String>();
            for (String code : preProdSizeCode) {
                if (!prodSizeCode.contains(code)) {
                    String insertQuery = "INSERT INTO size (CODE,NAME,description) VALUES('" + code + "','" + code
                            + "', NULL);";
                    qureyList.add(insertQuery);
                }
            }
            System.out.println("Total 'sizes' not in prod :" + qureyList.size());
            for (String query : qureyList) {
                System.out.println(query);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertQueryForSizes() {

        try {
            String temp = "'36S','36R','36T','36T1','38S','38R','38T','38T1','40S','40R','40T','40T1'";
            Statement st = connection.createStatement();
            Statement st1 = connection.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT id as id,code as code FROM size where code in ('18S','18R','18T','18T1','20S', '20R','20T','20T1','22S','22R','22T','22T1','24S','24R','24T','24T1','26S','26R','26T','26T1','28S','28R','28T','28T1','30S','30R','30T','30T1','32S','32R','32T','32T1','34S','34R','34T','34T1')");
            ResultSet rs1 = st1.executeQuery("SELECT SIZE_ID as sizeId FROM product_non_vap_size WHERE PRODUCT_ID=561");
            List<Integer> existingSizes = new ArrayList<>();
            while (rs1.next()) {
                existingSizes.add(rs1.getInt("sizeId"));
            }
            List<String> sizesQuery = new ArrayList<>();
            while (rs.next()) {
                if (existingSizes.contains(rs.getInt("id"))) {
                    System.out.println(rs.getString("code") + " already exists");
                } else {
                    System.out.println("Inserting " + rs.getString("code") + " for product id: 561: HT_P_20");
                    String genQuery = "INSERT INTO `product_non_vap_size` (PRODUCT_ID,SIZE_ID) values (561,"
                            + rs.getInt("id") + ");";
                    sizesQuery.add(genQuery);
                }
            }

            for (String sizeQuery : sizesQuery) {
                System.out.println(sizeQuery);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getConsumerMeasurementReport() {
        Map<Long, List<Long>> classSectionMap323 = new HashMap<Long, List<Long>>();
        Map<Long, List<Long>> classSectionMap375 = new HashMap<Long, List<Long>>();
        List<Long> sectList1 = new ArrayList<>();
        Map<Long, String> sectionMap = new HashMap<>();
        sectList1.add(1L);
        sectList1.add(6L);
        sectList1.add(7L);
        sectList1.add(8L);
        sectList1.add(9L);
        sectList1.add(10L);
        sectList1.add(11L);
        sectList1.add(12L);
        sectionMap.put(1L, "A");
        sectionMap.put(6L, "B");
        sectionMap.put(7L, "C");
        sectionMap.put(8L, "D");
        sectionMap.put(9L, "E");
        sectionMap.put(10L, "F");
        sectionMap.put(11L, "G");
        sectionMap.put(12L, "H");

        List<Long> sectList2 = new ArrayList<>();
        sectList2.add(4L);
        sectList2.add(5L);

        List<Long> genList1 = new ArrayList<>();

        List<Long> classList = new ArrayList<>();
        classList.add(4L);
        classList.add(5L);
        classList.add(6L);
        classList.add(7L);
        classList.add(8L);
        classList.add(9L);
        classList.add(10L);
        classList.add(11L);
        classList.add(12L);
        classList.add(13L);
        classList.add(14L);
        classList.add(15L);

        Map<Long, String> classMap = new HashMap<>();
        classMap.put(4L, "C 1");
        classMap.put(5L, "C 2");
        classMap.put(6L, "C 3");
        classMap.put(7L, "C 4");
        classMap.put(8L, "C 5");
        classMap.put(9L, "C 6");
        classMap.put(10L, "C 7");
        classMap.put(11L, "C 8");
        classMap.put(12L, "C 9");
        classMap.put(13L, "C 10");
        classMap.put(14L, "C 11");
        classMap.put(15L, "C 12");

        List<Long> genderId = new ArrayList<Long>();
        genderId.add(4L);
        genderId.add(5L);

        Map<Long, String> genderMap = new HashMap<>();
        genderMap.put(4L, "Boys");
        genderMap.put(5L, "Girls");

        List<Long> product1 = new ArrayList<Long>();
        product1.add(836L);
        product1.add(840L);
        product1.add(869L);
        product1.add(893L);
        product1.add(519L);
        product1.add(516L);
        product1.add(517L);
        product1.add(518L);

        // List<Long> product375 = new ArrayList<Long>();
        // product1.add(539L);
        // product1.add(505L);

        Map<Integer, String> productMap = new HashMap<>();
        productMap.put(516, "VKC - VELCRO SHOE - BLACK");
        productMap.put(517, "VKC - LACE SHOE - BLACK");
        productMap.put(518, " VKC - BUCKLE SHOE - BLACK");
        productMap.put(519, "VKC - LACE SHOE - WHITE");
        productMap.put(836, "POLO TEE PL-P-031 ARROW RED");
        productMap.put(840, " TRACK PANT TP-P-014 ARROW RED");
        productMap.put(869, "SHORTS TS-P-023 BLACK");
        productMap.put(893, "SOCKS SOC-RC-020 WHITE");

        for (Long classId : classList) {
            // classSectionMap323.put(classId, sectList2);
            classSectionMap375.put(classId, sectList1);
        }

        try {
            Statement st1 = connection.createStatement();
            for (Long classId : classSectionMap375.keySet()) {
                for (Long sectId : classSectionMap375.get(classId)) {
                    for (Long gender : genderId) {
                        String query = "select count(*) as count ,measurement.product_id as product_id from `consumer_measurement` measurement inner join consumer cons on measurement.consumer_id=cons.id where measurement.organization_id=344 and cons.class_id="
                                + classId + " and cons.section_id=" + sectId + " and cons.gender=" + gender
                                + " group by measurement.product_id";
                        ResultSet rs1 = st1.executeQuery(query);
                        while (rs1.next()) {
                            System.out.println(
                                    "Organization id : 344 : class id :" + classMap.get(classId) + " : section id :"
                                            + sectionMap.get(sectId) + " : Gender : " + genderMap.get(gender)
                                            + " : Product id :"
                                            + productMap.get(rs1.getInt("product_id"))
                                            + " :: Count : " + rs1.getInt("count"));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createSizeInsertQuery() {
        // String data =
        // "18S,20S,22S,18T,20T,22T,18R,20R,22R,24R,26R,28R,30R,32R,34R,36R,38R,40R,42R,44R,46R,18T1,20T1,22T1,24T1,26T1,28T1,30T1,32T1,34T1,36T1,38T1,40T1,42T1,44T1,46T1";
        String data = "24D,24E,24F,26D,26E,26F,28D,28E,28F,30D,30E,30F,32D,32E,32F,34D,34E,34F,36D,36E,36F,38D,38E,38F,40D,40E,40F,42D,42E,42F,44D,44E,44F";
        String[] dataArr = data.split(",");
        for (String size : dataArr) {
            System.out.println("INSERT INTO size (CODE,NAME,description) VALUES('" + size + "','" + size + "', NULL);");
        }
    }

    public void alterItemCodeName() {
        try {
            String oldCode = "ALS";
            String newCode = "ALSS";
            Statement st = connectionStockApp.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT item_id,item_code,item_name FROM items where ITEM_CODE like '%" + oldCode + "%'");
            while (rs.next()) {
                if (rs.getString("item_code").contains(oldCode)) {
                    String modifiedCode = rs.getString("item_code").replace(oldCode, newCode);
                    String modifiedName = rs.getString("item_name").replace(oldCode, newCode);
                    System.out.println("UPDATE items SET item_name='" + modifiedName + "',item_code='" + modifiedCode
                            + "' where item_id=" + rs.getInt("item_id") + ";");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createRestrictedAccessInsertQuery() {
        int x[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27,
                28, 29, 30, 31, 32, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54,
                55, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81,
                83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106,
                107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127,
                128, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 145, 146, 147, 148, 149,
                150, 151, 152, 153, 154, 155, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171,
                172, 173, 174, 175, 176, 177, 178, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 190, 191, 192,
                193, 194, 195, 196, 197, 199, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214,
                215, 216, 217, 218, 219, 221, 222, 223, 224, 225, 226, 227, 228, 229, 230, 231, 232, 233, 234, 235, 236,
                237, 238, 239, 240, 241, 242, 243, 244, 245, 246, 247, 248, 249, 251, 252, 253, 254, 255, 256, 257, 258,
                259, 260, 261, 262, 263, 264 };

        for (int i = 0; i < x.length; i++) {
            System.out.println("INSERT INTO `user_role_page_access` (user_access_id,user_role_page_id,STATUS) VALUE (6,"
                    + x[i] + ",0);");
        }
    }
}
