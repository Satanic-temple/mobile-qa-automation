package utils;

import config.Configuration;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.apache.commons.lang3.StringUtils.capitalize;

public class ZephyrCycleExcelReader {
    public final static String TEST_DATA_DIR = "/src/main/resources/testData";
    private static final String FILE_PATH = System.getProperty("user.dir") + File.separator + TEST_DATA_DIR + File.separator + "testData.xlsx";
    private static final String SHEET_NAME = "CycleMapping";
    private static Configuration config;

    public static String getCycleId() throws FileNotFoundException {
        config = Configuration.getInstance().loadConfiguration();
        String platform = config.getPlatform();
        String appName = config.getAppName();
        String module = System.getenv("CUCUMBER_TAGS");
      // String module ="ItemType";
         if (System.getenv("CUCUMBER_TAGS") !=null && !System.getenv("CUCUMBER_TAGS").isEmpty()){
             module=System.getenv("CUCUMBER_TAGS").replace("@","");
         }
        System.out.println("module is "+module);
       //if running locally
        if(module== null || module.isEmpty()){
            String localCycleid=config.getTestCycleId();
            System.out.println("Test Cycle id  is "+localCycleid);
            if(localCycleid !=null && !localCycleid.isEmpty()){
                return  localCycleid;
            }else{
                throw new RuntimeException("local run detected but nor zephyr cycle id found in data properties file");
            }
        }else{
            if (platform == null || appName == null) {
                throw new RuntimeException("Missing env vars: PLATFOEM/ ENVIRONMENT");
            }
            String columnHeader = String.format("TestCycleId_%s_%s", appName, capitalize(platform));
            try (FileInputStream fis = new FileInputStream(FILE_PATH);
                 Workbook workbook = new XSSFWorkbook(fis)) {
                Sheet sheet = workbook.getSheet(SHEET_NAME);
                Row headerRow = sheet.getRow(0);
                int targetColumn = -1;
                for (Cell cell : headerRow) {
                    String headerText = cell.getStringCellValue().trim().toLowerCase();
                    if (headerText.equalsIgnoreCase(columnHeader.toLowerCase())) {
                        targetColumn = cell.getColumnIndex();
                        break;
                    }
                }
                if (targetColumn == -1)
                    throw new RuntimeException("Column not found for : " + columnHeader);
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) continue;
                    Cell moduleCell = row.getCell(0);
                    if (moduleCell != null && moduleCell.getStringCellValue().trim().equalsIgnoreCase(module)) {
                        Cell idCell = row.getCell(targetColumn);
                        return idCell != null ? idCell.getStringCellValue().trim() : null;
                    }
                }
                throw new RuntimeException("No Zephyr Test Cycle id found for module " + module + ", Column= " + columnHeader);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}