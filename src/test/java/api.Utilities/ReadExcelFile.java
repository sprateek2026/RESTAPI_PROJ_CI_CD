package api.Utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ReadExcelFile {

 public static FileInputStream fis;

 public static XSSFWorkbook workbook;

 public static XSSFSheet excelsheet;

 public static XSSFRow row;

 public static XSSFCell cell;

 public static String getCellValue(String filename, String sheetname, int rowno, int cellno/*column no.*/)
 {

     try {
        fis = new FileInputStream(filename);

            workbook = new XSSFWorkbook(fis);

        excelsheet = workbook.getSheet(sheetname);
        cell = workbook.getSheet(sheetname).getRow(rowno).getCell(cellno);

        workbook.close();

         if (cell == null) return "";

         return switch (cell.getCellType()) {
             case STRING -> cell.getStringCellValue();
             case NUMERIC -> String.valueOf((int) cell.getNumericCellValue());
             case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
             default -> "";
         };
        }
     catch (Exception e) {
         DataFormatter formatter = new DataFormatter();
         return formatter.formatCellValue(cell);
     }
    }


    public static int getRowCount (String filename, String sheetname)
    {

        try

        {

            fis = new FileInputStream(filename);
            //create XSSFWorkBook Class object for excel file manipulation

            workbook = new XSSFWorkbook(fis);
            excelsheet =  workbook.getSheet(sheetname);

            //get total no. of rows
            int ttlRows = excelsheet.getLastRowNum() + 1;

            workbook.close();

            return ttlRows;

        }

        catch (Exception e)

        {

            return 0;

        }

    }

    public static int getColCount (String filename, String sheetname)
    {

        try

        {

            fis = new FileInputStream(filename);
            //create XSSFWorkBook Class object for excel file manipulation
            workbook = new XSSFWorkbook(fis);
             excelsheet =  workbook.getSheet(sheetname);

            //get total no. of columns
            int ttlCells = excelsheet.getRow(0).getLastCellNum();

            workbook.close();
            return ttlCells;

        }

        catch (Exception e)

        {

            return 0;

        }

    }



}
