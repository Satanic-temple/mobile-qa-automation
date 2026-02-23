package utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public static void getProductByCategoryFromExcel(String categoryName) throws IOException {
        ExcelUtils excelUtils= new ExcelUtils();
        excelUtils.readProductsByCategory("TestData",categoryName);
        ScenarioContext.setProducts(excelUtils.getProductNames());
        ScenarioContext.setOriginalPrices(excelUtils.getOriginalPrices());
        ScenarioContext.setLabel(excelUtils.getlabels());
        ScenarioContext.setQuantity(excelUtils.getQuantities());
        ScenarioContext.setDiscount(excelUtils.getDiscounts());
        ScenarioContext.setCartThreshold(excelUtils.getCartThresholds());
        ScenarioContext.setOfferedProduct(excelUtils.getOfferedProducts());
        ScenarioContext.setLimit(excelUtils.getLimits());

    }

}
