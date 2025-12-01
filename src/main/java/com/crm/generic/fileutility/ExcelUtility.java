package com.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	/**
	 * This method is used to fetch single cell value from excel
	 * 
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String getSingleDataFromExcelFile(String sheetName, int rowIndex, int cellIndex)
			throws EncryptedDocumentException, IOException, NullPointerException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\ninza_hrm.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Cell c = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df = new DataFormatter();
		String value = df.formatCellValue(c);
		return value;
	}

	/**
	 * This method is used to fetch multiple cell value from excel
	 * 
	 * @param sheetName
	 * @param startRowIndex
	 * @param startCellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public List<String> getMultipleDataFromExcelFile(String sheetName) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\ninza_hrm.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		DataFormatter df = new DataFormatter();
		List<String> a1 = new ArrayList<String>();
		for (int i = sh.getFirstRowNum(); i <= sh.getLastRowNum(); i++) {
			try {
				Row r = sh.getRow(i);
				for (int j = r.getFirstCellNum(); j < r.getLastCellNum(); j++) {
					Cell c = r.getCell(j);
					String value = df.formatCellValue(c);
					a1.add(value);
				}
			} catch (NullPointerException e) {
			}
		}
		return a1;
	}

}
