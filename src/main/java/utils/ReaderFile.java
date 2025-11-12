package utils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReaderFile {
    public static List<String[]> getLoinData() throws IOException {
        FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\LoginData.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook(file);
        XSSFSheet sheet=workbook.getSheet("Sheet1");

        List<String[]> loinData=new ArrayList<>();

        int totalrowsCount=sheet.getLastRowNum();
        for(int i=1;i<=totalrowsCount;i++){
            XSSFRow row=sheet.getRow(i);

            if(row==null) continue;

            String username=row.getCell(0).getStringCellValue().trim();
            String password=row.getCell(1).getStringCellValue().trim();
            loinData.add(new String[]{username,password});
        }
        workbook.close();
        file.close();
        return loinData;
    }
}
// FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\LoginData.xlsx");