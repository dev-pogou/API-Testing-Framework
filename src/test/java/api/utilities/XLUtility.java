package api.utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

    public class XLUtility {

        private FileInputStream fi;
        private Workbook workbook;
        private Sheet sheet;
        private String path;

        // Constructor
        public XLUtility(String path) {
            this.path = path;
        }

        // Get row count
        public int getRowCount(String sheetName) throws IOException {

            try (FileInputStream fi = new FileInputStream(path);
                 Workbook workbook = new XSSFWorkbook(fi)) {

                Sheet sheet = workbook.getSheet(sheetName);
                return sheet.getLastRowNum() + 1;
            }
        }

        // Get cell count
        public int getCellCount(String sheetName, int rowNum)
                throws IOException {

            try (FileInputStream fi = new FileInputStream(path);
                 Workbook workbook = new XSSFWorkbook(fi)) {

                Sheet sheet = workbook.getSheet(sheetName);
                Row row = sheet.getRow(rowNum);

                if (row == null) {
                    return 0;
                }

                return row.getLastCellNum();
            }
        }

        // Get cell data
        public String getCellData(
                String sheetName, int rowNum, int colNum)
                throws IOException {

            try (FileInputStream fi = new FileInputStream(path);
                 Workbook workbook = new XSSFWorkbook(fi)) {

                Sheet sheet = workbook.getSheet(sheetName);

                Row row = sheet.getRow(rowNum);

                if (row == null) {
                    return "";
                }

                Cell cell = row.getCell(
                        colNum,
                        Row.MissingCellPolicy.RETURN_BLANK_AS_NULL
                );

                if (cell == null) {
                    return "";
                }

                DataFormatter formatter = new DataFormatter();

                return formatter.formatCellValue(cell);
            }
        }

        // Get all Excel data
        public String[][] getSheetData(String sheetName)
                throws IOException {

            try (FileInputStream fi = new FileInputStream(path);
                 Workbook workbook = new XSSFWorkbook(fi)) {

                Sheet sheet = workbook.getSheet(sheetName);

                int rowCount = sheet.getLastRowNum();
                Row header = sheet.getRow(0);

                if (header == null) {
                    return new String[0][0];
                }

                int colCount = header.getLastCellNum();

                String[][] data = new String[rowCount][colCount];

                DataFormatter formatter = new DataFormatter();

                for (int i = 1; i <= rowCount; i++) {

                    Row row = sheet.getRow(i);

                    for (int j = 0; j < colCount; j++) {

                        if (row == null) {
                            data[i - 1][j] = "";
                        } else {

                            Cell cell = row.getCell(
                                    j,
                                    Row.MissingCellPolicy.RETURN_BLANK_AS_NULL
                            );

                            data[i - 1][j] =
                                    cell == null ? "" :
                                            formatter.formatCellValue(cell);
                        }
                    }
                }

                return data;
            }
        }


}
