package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

public class TestData {

    @DataProvider(name = "dataProviderCode")
    public Object[][] dataProviderCode(ITestContext context) throws EncryptedDocumentException, IOException {

        // Get rowIndex parameter from testng.xml
        String rowIndexParam = context.getCurrentXmlTest().getParameter("rowIndex");
        if (rowIndexParam == null) {
            throw new RuntimeException("Missing 'rowIndex' parameter in testng.xml");
        }

        int rowIndex;
        try {
            rowIndex = Integer.parseInt(rowIndexParam);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid 'rowIndex' value: " + rowIndexParam);
        }

        // Load Excel file
        FileInputStream fis = new FileInputStream(
            "C:\\Users\\Atul\\eclipse-workspace\\ZohoHRProject\\ExcelTestData1\\TestDataZohoHR.xlsx"
        );
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheet("LoginCred");

        if (sheet == null) {
            throw new RuntimeException("Sheet 'LoginCred' not found in Excel file");
        }

        Row row = sheet.getRow(rowIndex);
        if (row == null) {
            throw new RuntimeException("Row " + rowIndex + " not found in sheet 'LoginCred'");
        }

        String userId = row.getCell(1).getStringCellValue();
        String password = row.getCell(2).getStringCellValue();

        workbook.close();
        fis.close();

        // Return data as Object[][] for TestNG
        return new Object[][] { { userId, password } };
    }
}
//package Utility;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import org.apache.poi.EncryptedDocumentException;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.testng.ITestContext;
//import org.testng.annotations.DataProvider;
//
//public class TestData {
//
//	
//	@DataProvider(name="dataProviderCode")
//    public Object[][] dataProviderCode(ITestContext context) throws EncryptedDocumentException, IOException {
//        
//        String rowIndexParam = context.getCurrentXmlTest().getParameter("rowIndex");
//        //int rowIndex = (rowIndexParam != null) ? Integer.parseInt(rowIndexParam) : 0; // default to 0 if not provided//this is if else in one line
//       
//        int rowIndex = Integer.parseInt(rowIndexParam); //converting string value to int 
//        FileInputStream fis = new FileInputStream(
//            "C:\\Users\\Atul\\eclipse-workspace\\ZohoHRProject\\ExcelTestData1\\TestDataZohoHR.xlsx"
//        );
//        Workbook openSheet = WorkbookFactory.create(fis);
//
//        // Fetch data from the specified row
//        String userId = openSheet.getSheet("LoginCred").getRow(rowIndex).getCell(1).getStringCellValue();
//        String password = openSheet.getSheet("LoginCred").getRow(rowIndex).getCell(2).getStringCellValue();
//
//        // Return only that row
//        Object[][] objAsData = new Object[1][2];//eka welela 1 row and 2 column waparto so [1][2]
//        objAsData[0][0] = userId;
//        objAsData[0][1] = password;
//
//        return objAsData;
//    }
//
//}