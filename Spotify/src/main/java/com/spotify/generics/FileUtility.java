package com.spotify.generics;

	import java.io.FileInputStream;
	import java.io.FileOutputStream;
	import java.io.IOException;
	import java.util.Properties;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class FileUtility {
		public String getPropertyData(String KeyName) throws IOException {
			FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
			Properties p = new Properties();
			p.load(fis);
			String value = p.getProperty(KeyName);
			return value;
		}
		
		public String readExcelData(String sheetName , int rowIndex , int columnIndex) throws EncryptedDocumentException, IOException {
			FileInputStream fis = new FileInputStream("./src/test/resources/testscripts.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			String value = wb.getSheet(sheetName).getRow(rowIndex).getCell(columnIndex).getStringCellValue();
			return value;		
		}
		
		public void writeExcelData(String sheetName , int rowIndex , int columnIndex , String CellValue) throws EncryptedDocumentException, IOException {
			FileInputStream fis = new FileInputStream("./src/test/resources/testscripts.xlsx");
		    Workbook wb = WorkbookFactory.create(fis);
			wb.getSheet(sheetName).getRow(rowIndex).createCell(columnIndex).setCellValue(CellValue);
			
			FileOutputStream fos = new FileOutputStream("./src/test/resources/testscripts.xlsx");
			wb.write(fos);
			wb.close();
			
		}
		 
	}
	

