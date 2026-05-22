package lab8;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelReader {

    public static void main(String[] args) {
        String inputFile = "laborator8_input.xlsx";

        genereazaFisierCuMedieCalculata(inputFile, "laborator8_output2.xlsx");
        genereazaFisierCuMedieFormula(inputFile, "laborator8_output3.xlsx");

        System.out.println("Fisierele output au fost generate cu succes!");
    }

    public static void genereazaFisierCuMedieCalculata(String inputPath, String outputPath) {
        try (FileInputStream inputStream = new FileInputStream(new File(inputPath));
             XSSFWorkbook workbook = new XSSFWorkbook(inputStream)) {

            XSSFSheet sheet = workbook.getSheetAt(0);

            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell newCell = row.createCell(6);

                    if (i == 0) {
                        newCell.setCellValue("Medie Calculata Java");
                    } else {
                        double val1 = (row.getCell(3) != null) ? row.getCell(3).getNumericCellValue() : 0;
                        double val2 = (row.getCell(4) != null) ? row.getCell(4).getNumericCellValue() : 0;
                        double val3 = (row.getCell(5) != null) ? row.getCell(5).getNumericCellValue() : 0;

                        double media = (val1 + val2 + val3) / 3.0;
                        newCell.setCellValue(media);
                    }
                }
            }

            try (FileOutputStream outputStream = new FileOutputStream(outputPath)) {
                workbook.write(outputStream);
            }

        } catch (IOException e) {
            System.err.println("Eroare la generarea output2: " + e.getMessage());
        }
    }

    public static void genereazaFisierCuMedieFormula(String inputPath, String outputPath) {
        try (FileInputStream inputStream = new FileInputStream(new File(inputPath));
             XSSFWorkbook workbook = new XSSFWorkbook(inputStream)) {

            XSSFSheet sheet = workbook.getSheetAt(0);

            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell newCell = row.createCell(6);

                    if (i == 0) {
                        newCell.setCellValue("Medie Formula Excel");
                    } else {
                        int excelRowNum = i + 1;

                        String formula = "AVERAGE(D" + excelRowNum + ":F" + excelRowNum + ")";
                        newCell.setCellFormula(formula);
                    }
                }
            }

            try (FileOutputStream outputStream = new FileOutputStream(outputPath)) {
                workbook.write(outputStream);
            }

        } catch (IOException e) {
            System.err.println("Eroare la generarea output3: " + e.getMessage());
        }
    }
}