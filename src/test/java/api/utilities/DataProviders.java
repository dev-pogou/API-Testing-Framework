package api.utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

        String path = "src/test/resources/testdata/UserData.xlsx";

        // DataProvider 1: Get all Excel data
        @DataProvider(name = "AllData")
        public Object[][] getAllData() throws IOException {

            XLUtility xl = new XLUtility(path);

            int rows = xl.getRowCount("UserData");
            int cols = xl.getCellCount("UserData", 0);

            Object[][] data = new Object[rows - 1][cols];

            for (int i = 1; i < rows; i++) {

                for (int j = 0; j < cols; j++) {

                    data[i - 1][j] =
                            xl.getCellData("UserData", i, j);
                }
            }

            return data;
        }


        // DataProvider 2: Get only Username
        @DataProvider(name = "UserNameData")
        public Object[][] getUserName() throws IOException {

            XLUtility xl = new XLUtility(path);

            int rows = xl.getRowCount("UserData");

            Object[][] data = new Object[rows - 1][1];

            for (int i = 1; i < rows; i++) {

                data[i - 1][0] =
                        xl.getCellData("UserData", i, 0);
            }

            return data;
        }


}
