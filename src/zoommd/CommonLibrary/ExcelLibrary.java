package zoommd.CommonLibrary;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.openqa.selenium.NoSuchElementException;

public class ExcelLibrary {
	public static String sheetName;
	public static File file;
	static FileInputStream fin;
	static HSSFWorkbook wb;
	static HSSFSheet sheet;
	static HSSFRow row;
	static HSSFCell cell;
	static HSSFCellStyle style;
	static HSSFFont font;

	public static String readStringData(int rowNum, int cellNum)
			throws IOException, FileNotFoundException, NoSuchElementException {
		String data = "";
		try {
			wb = new HSSFWorkbook(new FileInputStream(file));
			sheet = wb.getSheet(sheetName);
			row = sheet.getRow(rowNum);
			if (row != null) {
				cell = row.getCell(cellNum);
				if (cell != null && cell.getCellType() != CellType.BLANK) {
					DataFormatter formatter = new DataFormatter();
					data = formatter.formatCellValue(cell).trim();
				} 
				else if(cell == null) {
					
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in readStringData " + e.getMessage());
			throw e;
		}
		wb.close();
		return data;
	}

	public static boolean isDataAvailable(String data) {
		try {
			if (data != null && data != "") {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			System.out.println("Exception in readStringData " + e.getMessage());
		}
		return false;
	}

	public static int numberofRows() throws IOException, FileNotFoundException {
		int rowscount = 0;
		try {
			wb = new HSSFWorkbook(new FileInputStream(file));
			sheet = wb.getSheet(sheetName);
			rowscount = sheet.getLastRowNum() - sheet.getFirstRowNum();
			wb.close();
		} catch (Exception e) {
			System.out.println("Exception in numberofRows " + e.getMessage());
		}
		return rowscount;
	}

	public static int numberofCells(int rowNum) throws IOException, FileNotFoundException {
		int cellscount = 0;
		try {
			wb = new HSSFWorkbook(new FileInputStream(file));
			row = wb.getSheet(sheetName).getRow(rowNum);
			cellscount = row.getLastCellNum() - row.getFirstCellNum();
			wb.close();
		} catch (Exception e) {
			System.out.println("Exception in numberofCells " + e.getMessage());
		}
		return cellscount;
	}

	public static void writeData(int rowNum, int cellNum, String data) throws IOException, FileNotFoundException {

		try {
			wb = new HSSFWorkbook(new FileInputStream(file));
			sheet = wb.getSheet(sheetName);
			style = wb.createCellStyle();
			font = wb.createFont();
			if (data.equalsIgnoreCase("PASS")) {
				font.setColor(IndexedColors.GREEN.getIndex());
				// font.setBold(true);
			} else if (data.equalsIgnoreCase("FAIL")) {
				font.setColor(HSSFFont.COLOR_RED);
				// font.setBold(true);
			} else {
				font.setColor(HSSFFont.COLOR_NORMAL);
			}
			style.setFont(font);
			row = sheet.getRow(rowNum);
			cell = row.createCell(cellNum);
			cell.setCellValue(data);
			cell.setCellStyle(style);
			FileOutputStream outputStream = new FileOutputStream(file);
			wb.write(outputStream);
			wb.close();
		} catch (Exception e) {
			System.out.println("Exception in writeData " + e.getMessage());

		}
	}

}