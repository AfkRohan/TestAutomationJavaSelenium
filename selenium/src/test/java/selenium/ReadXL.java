package selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadXL {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\test\\resources\\MT.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("Sheet1");
		
		for(int i=4; i<=sh.getLastRowNum(); i++) {
			Row row = sh.getRow(i);
		
		for(int j=1;j<row.getLastCellNum();j++) {
			Cell cell = row.getCell(j);
		
		if(cell!=null) {
			try{
			System.out.print(cell.getStringCellValue()+" ");
			}
			catch(Exception e) {
				System.out.print(cell.getNumericCellValue()+ " ");	
			}
		}
		}
		System.out.println();
		}
	}

}
