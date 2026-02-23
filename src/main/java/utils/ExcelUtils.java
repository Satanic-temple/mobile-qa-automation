package utils;

import config.Configuration;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHighlightColor;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ExcelUtils {
    private File outputFile;
    public final static String TEST_DATA_DIR = "/src/main/resources/testData";
    private static final String FILE_PATH = System.getProperty("user.dir") + File.separator + TEST_DATA_DIR + File.separator + "testData.xlsx"; // Update path if needed
    private static Configuration config;
    private List<String>    productNames = new ArrayList<>();
    private List<String> storeIds = new ArrayList<>();
    private List<String> originalPrices = new ArrayList<>();
    private List<String> labels = new ArrayList<>();
    private List<String> quantities = new ArrayList<>();
    private List<String> discounts = new ArrayList<>();
    private List<String> cartThresholds = new ArrayList<>();
    private List<String> offeredProducts = new ArrayList<>();
    private List<String> limits = new ArrayList<>();

    public ExcelUtils(){
        config = Configuration.getInstance().loadConfiguration();
    }

    public static String readMobileNumber(String testCaseID,String platform) {
        String sheetName = "Login Details";
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("sheet not found:" + sheetName);
            }
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new RuntimeException("Header row is missing in excel sheet");
            }

            int platformColumnIndex = 0;
            int testCaseColumnIndex = 0;
            // Get platform and testCaseID column indexes
            for (Cell cell : headerRow) {
                if (cell.getStringCellValue().trim().equalsIgnoreCase("testCaseID")) {
                    testCaseColumnIndex = cell.getColumnIndex();
                }
                if (cell.getStringCellValue().trim().equalsIgnoreCase(platform)) {
                    platformColumnIndex = cell.getColumnIndex();
                }
            }
            if (platformColumnIndex == 0) {
                throw new RuntimeException("Platform column not found: " + platform);
            }
            // Look for the row with the given testCaseID
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row.getCell(testCaseColumnIndex).getStringCellValue().trim().equalsIgnoreCase(testCaseID)) {
                    return row.getCell(platformColumnIndex).getStringCellValue();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel: " + e.getMessage());
        }
        throw new RuntimeException("No mobile number found for testCaseId " + testCaseID + " and platform " + platform);
    }

    public static String getStoreAddress(String storeId) throws IOException {
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            // Get the "Store Details" sheet
            Sheet sheet = workbook.getSheet("Store Details");
            if (sheet == null) {
                throw new IOException("Sheet 'Store Details' not found in the workbook.");
            }

            // Iterate over the rows to find the storeId and return the corresponding address
            for (Row row : sheet) {
                Cell storeIdCell = row.getCell(0);
                if (storeIdCell != null && storeIdCell.getCellType() == CellType.STRING) {
                    if (storeIdCell.getStringCellValue().equals(storeId)) {
                        // Ensure the second column (address) exists and is a string
                        Cell addressCell = row.getCell(1);
                        if (addressCell != null && addressCell.getCellType() == CellType.STRING) {
                            workbook.close();
                            fis.close();
                            return addressCell.getStringCellValue();

                        } else {
                            throw new IOException("Address not found for storeId: " + storeId);
                        }
                    }
                }
            }

            // If storeId is not found
            throw new IOException("StoreId " + storeId + " not found in the sheet.");
        } catch (IOException e) {
            // Catch and rethrow the exception with more details
            throw new IOException("Error reading the Excel file: " + e.getMessage(), e);
        }
    }

    public static String getZip(String storeId) throws IOException {
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            // Get the "Store Details" sheet
            Sheet sheet = workbook.getSheet("Store Details");
            if (sheet == null) {
                throw new IOException("Sheet 'Store Details' not found in the workbook.");
            }

            // Iterate over the rows to find the storeId and return the corresponding address
            for (Row row : sheet) {
                Cell storeIdCell = row.getCell(0);
                if (storeIdCell != null && storeIdCell.getCellType() == CellType.STRING) {
                    if (storeIdCell.getStringCellValue().equals(storeId)) {
                        // Ensure the second column (address) exists and is a string
                        Cell addressCell = row.getCell(2);
                        if (addressCell != null && addressCell.getCellType() == CellType.STRING) {
                            workbook.close();
                            fis.close();
                            return addressCell.getStringCellValue();

                        } else {
                            throw new IOException("Address not found for storeId: " + storeId);
                        }
                    }
                }
            }

            // If storeId is not found
            throw new IOException("StoreId " + storeId + " not found in the sheet.");
        } catch (IOException e) {
            // Catch and rethrow the exception with more details
            throw new IOException("Error reading the Excel file: " + e.getMessage(), e);
        }
    }

    public static String getDeliveryAddress(String storeId) throws IOException {
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            // Get the "Store Details" sheet
            Sheet sheet = workbook.getSheet("Store Details");
            if (sheet == null) {
                throw new IOException("Sheet 'Store Details' not found in the workbook.");
            }

            // Iterate over the rows to find the storeId and return the corresponding address
            for (Row row : sheet) {
                Cell storeIdCell = row.getCell(0);
                if (storeIdCell != null && storeIdCell.getCellType() == CellType.STRING) {
                    if (storeIdCell.getStringCellValue().equals(storeId)) {
                        // Ensure the second column (address) exists and is a string
                        Cell addressCell = row.getCell(3);
                        if (addressCell != null && addressCell.getCellType() == CellType.STRING) {
                            workbook.close();
                            fis.close();
                            return addressCell.getStringCellValue();

                        } else {
                            throw new IOException("Address not found for storeId: " + storeId);
                        }
                    }
                }
            }

            // If storeId is not found
            throw new IOException("StoreId " + storeId + " not found in the sheet.");
        } catch (IOException e) {
            // Catch and rethrow the exception with more details
            throw new IOException("Error reading the Excel file: " + e.getMessage(), e);
        }

    }

    //store item names in separate sheet per store

    public void updateTestDataSheet(Workbook workbook) throws Exception {
        Sheet testDataSheet = workbook.getSheet("TestData");

        if (testDataSheet == null) {
            System.out.println("TestData sheet not found");
            return;
        }

        for (int rowIdx = 1; rowIdx <= testDataSheet.getLastRowNum(); rowIdx++) {
            Row tdRow = testDataSheet.getRow(rowIdx);
            if (tdRow == null) continue;
            Cell storeIdCell = tdRow.getCell(1);
            Cell categoryCell = tdRow.getCell(2);
            if (storeIdCell == null || categoryCell == null) continue;
            String storeId = storeIdCell.getStringCellValue().trim();
            String category = categoryCell.getStringCellValue().trim();

            clearOldValues(tdRow, 3);

            Sheet storeSheet = workbook.getSheet(storeId);
            if (storeSheet == null) {
                System.out.println("Store sheet not found for: " + storeId);
                continue;
            }
            boolean updated = false;

            for (int storeRowIdx = 1; storeRowIdx <= storeSheet.getLastRowNum(); storeRowIdx++) {
                Row storeRow = storeSheet.getRow(storeRowIdx);
                if (storeRow == null) continue;
                Cell storeCategory = storeRow.getCell(0);
                if (storeCategory == null || !category.equals(storeCategory.getStringCellValue().trim())) {
                    continue;
                }

                int colIdx = 1;
                int tdColIdx = 3;
                int sets = 0;

                while (colIdx < storeRow.getLastCellNum() && sets < 3) {
                    Cell item = storeRow.getCell(colIdx);
                    if (item == null || item.getStringCellValue().trim().isEmpty()) break;
                    Cell discount = storeRow.getCell(colIdx + 1);
                    Cell quantity = storeRow.getCell(colIdx + 2);
                    Cell threshold = storeRow.getCell(colIdx + 3);
                    Cell label = storeRow.getCell(colIdx + 4);
                    Cell limit = storeRow.getCell(colIdx + 5);
                    Cell originalPrice = storeRow.getCell(colIdx + 6);
                    Cell offeredProduct = storeRow.getCell(colIdx + 7);

                    tdRow.createCell(tdColIdx++).setCellValue(item.getStringCellValue().trim());
                    tdRow.createCell(tdColIdx++).setCellValue(discount != null ? discount.getStringCellValue().trim() : "");
                    tdRow.createCell(tdColIdx++).setCellValue(quantity != null ? quantity.getStringCellValue().trim() : "");
                    tdRow.createCell(tdColIdx++).setCellValue(threshold != null ? threshold.getStringCellValue().trim() : "");
                    tdRow.createCell(tdColIdx++).setCellValue(label != null ? label.getStringCellValue().trim() : "");
                    tdRow.createCell(tdColIdx++).setCellValue(limit != null ? limit.getStringCellValue().trim() : "");
                    tdRow.createCell(tdColIdx++).setCellValue(originalPrice != null ? originalPrice.getStringCellValue().trim() : "");
                    tdRow.createCell(tdColIdx++).setCellValue(offeredProduct != null ? offeredProduct.getStringCellValue().trim() : "");
                    colIdx += 8;
                    sets++;
                }
                updated = true;
                break;
            }
            if (!updated) {
                System.out.println("No matching item found for store: " + storeId + ", category: " + category);
            }
        }
    }

    private void clearOldValues(Row row, int startColumn) {
        int lastCell = row.getLastCellNum();
        for (int col = startColumn; col < lastCell; col++) {
            Cell cell = row.getCell(col);
            if (cell == null) continue;
            cell.setCellValue("");
        }
    }

    public void clearDataButKeepHaeders(Sheet sheet) {
        int lastRow = sheet.getLastRowNum();
        for (int rowIdx = 1; rowIdx <= lastRow; rowIdx++) {
            Row row = sheet.getRow(rowIdx);
            if (row == null) continue;

            int lastCell = row.getLastCellNum();

            for (int cellIdx = 1; cellIdx < lastCell; cellIdx++) {
                Cell cell = row.getCell(cellIdx);
                if (cell == null) continue;
                cell.setCellValue("");
            }
        }
    }

    public List<String> getProductNames() {
        return productNames;
    }
    public List<String> getQuantities() {
        return quantities;
    }
    public List<String> getStoreIds() {
        return storeIds;
    }
    public List<String> getOriginalPrices() {
        return originalPrices;
    }
    public List<String> getlabels(){
        return labels;
    }
    public List<String> getDiscounts(){
        return discounts;
    }
    public List<String> getCartThresholds(){
        return cartThresholds;
    }
    public List<String> getOfferedProducts(){
        return offeredProducts;
    }
    public List<String> getLimits(){
        return limits;
    }

    public void readProducts(String sheetName, String testCaseId) throws IOException {
        productNames.clear();
        storeIds.clear();
        originalPrices.clear();
        labels.clear();
        quantities.clear();
        discounts.clear();
        cartThresholds.clear();
        offeredProducts.clear();
        limits.clear();

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            for(Row row: sheet){
                Cell testCaseCell= row.getCell(0);
                if(testCaseCell==null)continue;
                if(testCaseCell.toString().equalsIgnoreCase(testCaseId)) {
                    Cell storeId=row.getCell(1);
                    storeIds.add(storeId.toString());
                }

                if (testCaseCell.toString().trim().equalsIgnoreCase(testCaseId.trim())) {

                    Arrays.asList(3, 11, 19).forEach(index -> {
                        Cell product = row.getCell(index);
                        productNames.add(product != null ? product.toString() : "");
                    });

                    Arrays.asList(4, 12, 20).forEach(index -> {
                        Cell discount = row.getCell(index);
                        discounts.add(discount != null ? discount.toString() : "");
                    });

                    Arrays.asList(5, 13, 21).forEach(index -> {
                        Cell quantity = row.getCell(index);
                        quantities.add(quantity != null ? quantity.toString() : "");
                    });

                    Arrays.asList(6, 14, 22).forEach(index -> {
                        Cell cartThreshold = row.getCell(index);
                        cartThresholds.add(cartThreshold != null ? cartThreshold.toString() : "");
                    });

                    Arrays.asList(7, 15, 23).forEach(index -> {
                        Cell label = row.getCell(index);
                        labels.add(label != null ? label.toString() : "");
                    });

                    Arrays.asList(8, 16, 24).forEach(index -> {
                        Cell limit = row.getCell(index);
                        limits.add(limit != null ? limit.toString() : "");
                    });

                    Arrays.asList(9, 17, 25).forEach(index -> {
                        Cell priceCell = row.getCell(index);
                        originalPrices.add(priceCell != null ? priceCell.toString() : "");
                    });

                    Arrays.asList(10, 18, 26).forEach(index -> {
                        Cell offeredProduct = row.getCell(index);
                        offeredProducts.add(offeredProduct != null ? offeredProduct.toString() : "");
                    });
                    break;
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void readProductsByCategory(String sheetName, String category) throws IOException {
        productNames.clear();
        originalPrices.clear();
        labels.clear();
        quantities.clear();
        discounts.clear();
        cartThresholds.clear();
        offeredProducts.clear();
        limits.clear();

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            for(Row row: sheet){
                Cell testCaseCell= row.getCell(2);
                if(testCaseCell==null)continue;

                if (testCaseCell.toString().equalsIgnoreCase(category)) {

                    Arrays.asList(3, 11, 19).forEach(index -> {
                        Cell product = row.getCell(index);
                        productNames.add(product != null ? product.toString() : "");
                    });

                    Arrays.asList(4, 12, 20).forEach(index -> {
                        Cell discount = row.getCell(index);
                        discounts.add(discount != null ? discount.toString() : "");
                    });

                    Arrays.asList(5, 13, 21).forEach(index -> {
                        Cell quantity = row.getCell(index);
                        quantities.add(quantity != null ? quantity.toString() : "");
                    });

                    Arrays.asList(6, 14, 22).forEach(index -> {
                        Cell cartThreshold = row.getCell(index);
                        cartThresholds.add(cartThreshold != null ? cartThreshold.toString() : "");
                    });

                    Arrays.asList(7, 15, 23).forEach(index -> {
                        Cell label = row.getCell(index);
                        labels.add(label != null ? label.toString() : "");
                    });

                    Arrays.asList(8, 16, 24).forEach(index -> {
                        Cell limit = row.getCell(index);
                        limits.add(limit != null ? limit.toString() : "");
                    });

                    Arrays.asList(9, 17, 25).forEach(index -> {
                        Cell priceCell = row.getCell(index);
                        originalPrices.add(priceCell != null ? priceCell.toString() : "");
                    });

                    Arrays.asList(10, 18, 26).forEach(index -> {
                        Cell offeredProduct = row.getCell(index);
                        offeredProducts.add(offeredProduct != null ? offeredProduct.toString() : "");
                    });
                    break;
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //check if any missing product then iterate to another store
    public void refineData(Workbook workbook) throws IOException {
        Sheet testDataSheet = workbook.getSheet("TestData");

        //Loop through TestData sheet
        for(int i=1; i<=testDataSheet.getLastRowNum();i++){
            Row testRow = testDataSheet.getRow(i);
            if(testRow == null) continue;

            Cell categoryCell= testRow.getCell(2); //column category
            Cell productCell= testRow.getCell(3);  //selected product1

            if(categoryCell==null) continue;
            String category =categoryCell.getStringCellValue().trim();

            if(productCell==null || productCell.getStringCellValue().trim().isEmpty()){
                boolean found =false;
                //missing product
                for(int s=0;s<workbook.getNumberOfSheets();s++){
                    Sheet storesheet = workbook.getSheetAt(s);
                    String sheetName=storesheet.getSheetName();

                    //skip non-store sheets
                    if(sheetName.equalsIgnoreCase("TestData")||sheetName.equalsIgnoreCase("Store Details")||sheetName.equalsIgnoreCase("Login Details"))continue;

                    for(int j=1;j<=storesheet.getLastRowNum();j++){
                        Row storeRow = storesheet.getRow(j);
                        if(storeRow==null)continue;

                        Cell storeCategoryCell =storeRow.getCell(0);
                        if(storeCategoryCell==null)continue;

                        String storeCategory=storeCategoryCell.getStringCellValue().trim();

                        if(category.equals(storeCategory)){//

                            testRow.getCell(1,Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(sheetName);

                            int sourceStartCol=1;  //Item1 onwards
                            int destStartCol=3;

                            int lastCell=storeRow.getLastCellNum();
                            for(int c=sourceStartCol;c<lastCell;c++){
                                Cell srcCell =storeRow.getCell(c,Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                                Cell destCell=testRow.getCell(destStartCol+(c-sourceStartCol),Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);


                                CellStyle style = workbook.createCellStyle();
                                style.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
                                style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
                                destCell.setCellStyle(style);
                            //CopyCellValue(srcCell,destCell);
                                if(srcCell==null){
                                    destCell.setBlank();
                                    return;
                                }
                                switch (srcCell.getCellType()){
                                    case STRING: destCell.setCellValue(srcCell.getStringCellValue());break;
                                    case NUMERIC: destCell.setCellValue(srcCell.getNumericCellValue());break;
                                    case BOOLEAN: destCell.setCellValue(srcCell.getBooleanCellValue());break;
                                    case FORMULA:destCell.setCellValue(srcCell.getCellFormula());break;
                                    default: destCell.setBlank();break;
                                }
                            }
                            found=true;
                            break;
                        }
                    }
                }
            }
        }
    }

    private String getCellValue(Row row, int cellNum){
        Cell cell= row.getCell(cellNum);
        if(cell==null){
            return "";
        }
        switch (cell.getCellType()){
            case STRING: return cell.getStringCellValue().trim();
            case NUMERIC: return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:return (cell.getCellFormula());
            case BLANK:
            default: return "";
        }
    }
    public void replaceBasketThreshold(Workbook workbook) throws IOException {
        Sheet testDataSheet = workbook.getSheet("TestData");
        Map<String, String> generic= new HashMap<>();
        for (Row r:testDataSheet){
            if(r.getRowNum()==0)continue;
            String category = getCellValue(r,2);
            String store = getCellValue(r,1);
            String product = getCellValue(r,3);
            if(category.startsWith("storeProducts_$5-10")){
                generic.put(category + "_" + store,product);//e.g: storeProducts_$5-10_US_39216
            }
        }

        //highlight style
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        //replace
        for(Row r:testDataSheet){
            if(r==null || r.getRowNum()==0) continue;
            String product= getCellValue(r,3);    //r.getCell(3).getStringCellValue();
            String category= getCellValue(r,2);
            String store = getCellValue(r,1);

            if("Basket Threshold Offer".equalsIgnoreCase(product)|| "CN7NOW Delivery Fees".equalsIgnoreCase(product) || "7NOW Delivery Fee".equalsIgnoreCase(product)){
                String key = "storeProducts_$5-10"+ (category.endsWith("_US") ? "_US":"_CA") + "_" + store;

                String genericProduct= generic.get(key);
                if(genericProduct!=null) {
                    //replace product name
                    Cell c= r.getCell(3);
                    if(c==null) c= r.createCell(3);
                    c.setCellValue(genericProduct);
                    c.setCellStyle(style);

                }
            }
        }
    }

    
    public static void writeResultsToExcel(Map<String, String> testResults, Map<String, String> testComments, Configuration config) {

        config = Configuration.getInstance().loadConfiguration();
        if (!"true".equalsIgnoreCase(config.getUpdateTestCycle())) {
            System.out.println("UpdateTestCycle is false; skipping Excel write.");
            return;
        }

        String appName = config.getAppName();
        String platform = config.getPlatform();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String dateTime = LocalDateTime.now().format(formatter);

        // Folder path
        String folderPath = "Test_results";

        // Ensure the folder exists
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();  // Create folder and any nonexistent parent dirs
        }

        // Save file inside Test_results folder
        String fileName = String.format("%s_%s_%s.xlsx", appName, platform, dateTime);
        String filePath = folderPath + File.separator + fileName;

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Test Results");

        // Header row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("TestCaseKey");
        header.createCell(1).setCellValue("Status");
        header.createCell(2).setCellValue("Comment");

        int rowNum = 1;
        for (String key : testResults.keySet()) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(key);
            row.createCell(1).setCellValue(testResults.get(key));
            row.createCell(2).setCellValue(testComments.getOrDefault(key, ""));
        }

        // Auto size columns
        for (int i = 0; i < 3; i++) {
            sheet.autoSizeColumn(i);
        }

        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
            System.out.println("Test results written to Excel file: " + filePath);
        } catch (IOException e) {
            System.err.println("Error writing Excel file: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Reads email recipients from the "Automated Mail DL" sheet.
     * @return Comma-separated email addresses
     */
    public static String getEmailRecipients() {
        List<String> recipients = new ArrayList<>();
        FileInputStream fis = null;
        Workbook workbook = null;
        
        try {
            fis = new FileInputStream(FILE_PATH);
            workbook = WorkbookFactory.create(fis);
            
            Sheet sheet = workbook.getSheet("Automated Mail DL");
            if (sheet == null) {
                System.err.println("[ExcelUtils] Sheet 'Automated Mail DL' not found in Excel file");
                return "";
            }
            
            // Read first column (skip header row)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell cell = row.getCell(0);
                    if (cell != null) {
                        String email = getStaticCellValue(cell).trim();
                        if (!email.isEmpty() && email.contains("@")) {
                            recipients.add(email);
                        }
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("[ExcelUtils] Error reading email recipients: " + e.getMessage());
            return "";
        } finally {
            try {
                if (workbook != null) workbook.close();
                if (fis != null) fis.close();
            } catch (Exception e) {
                System.err.println("[ExcelUtils] Error closing Excel file: " + e.getMessage());
            }
        }
        
        // Return comma-separated emails
        return String.join(", ", recipients);
    }
    
    /**
     * Static helper method to get cell value as string
     */
    private static String getStaticCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue().trim();
            case NUMERIC: return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA: return cell.getCellFormula();
            case BLANK:
            default: return "";
        }
    }
}
