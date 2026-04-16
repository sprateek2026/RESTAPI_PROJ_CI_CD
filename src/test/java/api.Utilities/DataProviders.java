package api.Utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {


    @DataProvider(name = "Alldata")
    public String[][] userdataprovider(){

String filename= System.getProperty("user.dir")+"//TestData//TestData.xlsx";

 int rowcount = ReadExcelFile.getRowCount(filename,"Sheet1");
 int colcount = ReadExcelFile.getColCount(filename,"Sheet1");

 String[][] userdata = new String[rowcount-1][colcount];

 for( int rowno =1;rowno< rowcount;rowno++){

     for(int colno =0;colno<colcount;colno++){

     userdata[rowno-1][colno] = ReadExcelFile.getCellValue(filename,"Sheet1",rowno,colno);
     }
 }
        return userdata;
    }



    @DataProvider(name = "usernamedata")
    public static String[] usernamedataprovider(){

        String filename= System.getProperty("user.dir")+"//TestData//TestData.xlsx";

        int rowcount = ReadExcelFile.getRowCount(filename,"Sheet1");
        //int colcount = ReadExcelFile.getColCount(filename,"Sheet1");

        String[] usernamedata = new String[rowcount];

        for( int rowno =1;rowno<=rowcount;rowno++){

        usernamedata[rowno-1] = ReadExcelFile.getCellValue(filename,"Sheet1",rowno,1);
        }
        return usernamedata;
    }





}
