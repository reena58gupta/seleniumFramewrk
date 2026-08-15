package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public static void main(String[] args) throws IOException {
		String sheetName = "Project3", colName = "TestCase";
		String filePath = System.getProperty("user.dir") + "\\TestData.xlsx";
		ExcelReader er = new ExcelReader();

		FileInputStream fis = new FileInputStream(new File(filePath));
		XSSFWorkbook workBook = new XSSFWorkbook(fis);
		int sheetCnt, i = 0;
		XSSFSheet sheet = null;
		sheetCnt = workBook.getNumberOfSheets();
		while (sheetCnt > i) {

			if (workBook.getSheetName(i).equalsIgnoreCase(sheetName)) {
				sheet = workBook.getSheetAt(i);
				break;
			}
			i++;
		}		
		er.allrowsData(sheet);
		System.out.println("Actual used num of rows in sheet"+sheet.getPhysicalNumberOfRows());
		Iterator<Row> rows = sheet.iterator();
		//to get how many actual cells are there in one row. 
		XSSFRow row=sheet.getRow(0);
		System.out.println("Actual used num of cells in one row"+row.getLastCellNum());
		
		DataFormatter formatter= new DataFormatter();
		formatter.formatCellValue(row.getCell(0));
		System.out.println("Formatted data of cell:"+formatter.formatCellValue(row.getCell(0)));
		
		// converts any type(Numeric, Boolean, Formula) of cell value to string 
		//Prevents NullPointerException errors by returning an empty string for blank cells.
		
		int cellNum = er.colNumber(colName, rows.next());
		// int cellCnt = rw.getPhysicalNumberOfCells();
		er.cellData(cellNum, rows);
	

	}

	public int colNumber(String colName, Row rw) {
		int j = 0, cellNum = 0;

		Iterator<Cell> col = rw.cellIterator();
		System.out.println("Column data present:" + col.hasNext());
		while (col.hasNext()) {
			Cell cs = col.next();
			if (cs.getStringCellValue().equals(colName)) {
				cellNum = j;
				System.out.println("ColumnNum:" + cellNum);
				System.out.println("ColumnName:" + cs.getStringCellValue());
				break;
			} else
				j++;
		}
		return cellNum;
	}

	public void cellData(int cellNum, Iterator<Row> rows) {
		Row rw;
		while (rows.hasNext()) {
			rw = rows.next();
			System.out.println(rw.getCell(cellNum));
		}
	}

	public void allrowsData(XSSFSheet sheet) {
		Iterator<Row> rows = sheet.iterator();
		Row firstRow, rw;
		Cell c;
				
		while (rows.hasNext())
		{
			int j=0;
			rw = rows.next();
			Iterator<Cell> col = rw.cellIterator();
			while(col.hasNext())
			{
				c=col.next();
				CellType type=c.getCellType();
				switch (type)
				{
				case STRING :
					System.out.print("ColumnData("+j+"):"+c.getStringCellValue()+"\t");
					break;
				case NUMERIC:
					if(DateUtil.isCellDateFormatted(c))
					{
						System.out.print("ColumnData("+j+"):"+c.getDateCellValue()+"\t");
					}
					else
						NumberToTextConverter.toText(c.getNumericCellValue());
						System.out.print("ColumnData("+j+"):"+c.getNumericCellValue()+"\t");
					break;
				case FORMULA:
					System.out.print(c.getCachedFormulaResultType()+"\t");
					System.out.print("ColumnData("+j+")"+c.getNumericCellValue()+"\t");
					break;
				default: 
					break;
				}
			
				j++;
			}
			System.out.println("");
		}
	}

}
