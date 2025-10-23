package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtil {
    public static List<Object[]> getTestData(String filePath, String sheetName) {
        List<Object[]> data = new ArrayList<>();
        try {
            FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            Iterator<Row> rows = sheet.iterator();
            rows.next(); // skip header

            while (rows.hasNext()) {
                Row row = rows.next();
                String fname = row.getCell(0).getStringCellValue();
                String lname = row.getCell(1).getStringCellValue();
                String email = row.getCell(2).getStringCellValue();
                String mobile = row.getCell(3).getStringCellValue();
                data.add(new Object[]{fname, lname, email, mobile});
            }
            workbook.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}
