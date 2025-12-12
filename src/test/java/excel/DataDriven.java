package excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDriven {

	// Identify the testcases coloum by scanning the entire 1st row
	// once coloumn is indentify then scan entire testcases column to identify
	// purchase testcase
	// purchase testcase row
	// after you grab purchase testcase row = then pull all data of the row and feed
	// into test

	public ArrayList<String> getdata(String testcaseName ,String sheetname) throws IOException {

		System.out.println(new java.io.File("C:\\Users\\Akshay chauhan\\Desktop\\exceldemo.xlsx").exists());
		ArrayList<String> a = new ArrayList<String>();
		// fileinputstream class which have ability to read any file
		FileInputStream fis = new FileInputStream("C:\\Users\\Akshay chauhan\\Desktop\\exceldemo.xlsx");
		try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			int sheets = workbook.getNumberOfSheets();
			for (int i = 0; i < sheets; i++) {
				if (workbook.getSheetName(i).equalsIgnoreCase(sheetname)) {
					XSSFSheet sheet = workbook.getSheetAt(i);

					// Identify the testcases columns by scanning the entire 1st row
					Iterator<Row> rows = sheet.iterator(); // sheet is collection of rows
					Row firstrow = rows.next();
					Iterator<Cell> ce = firstrow.cellIterator(); // rows is collection of cells
					int k = 0;
					int coloumn = 0;
					while (ce.hasNext()) {
						Cell value = ce.next();
						if (value.getStringCellValue().equalsIgnoreCase("Testcases")) {
							coloumn = k;
						}
						k++;
					}
					System.out.println(coloumn);
					// once coloumn is identified then scan entire testcase coloum to identify
					// purchase testcase row
					while (rows.hasNext()) {
						Row r = rows.next();
						if (r.getCell(coloumn).getStringCellValue().equalsIgnoreCase(testcaseName)) {
							// after you grab purchase testcase row = pull all the data from the row and feed into test
							Iterator<Cell> cv = r.cellIterator();
							while (cv.hasNext()) {
								Cell c = cv.next();
								if (c.getCellType() == CellType.STRING) {
									a.add(c.getStringCellValue());

								} else {
									a.add(NumberToTextConverter.toText(c.getNumericCellValue()));
									// a.add(c.getNumericCellValue());
								}
								// System.out.println(cv.next().getStringCellValue());
							}
						}
					}
				}
			}
		}
		return a;
	}

	public static void main(String[] args) throws IOException {

	}
}
