package org.demo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.task.UtiliyClassEx;

public class ExcelRead extends UtiliyClassEx {

	public static void main(String[] args) throws IOException {
		
		openXL("C:\\\\Users\\\\dell\\\\Documents\\\\Book1.xlsx","Sheet1");
		
		System.out.println(getRows());
		
		System.out.println(getCells(0));
		System.out.println(getCells(1));
		System.out.println(getCells(2));
		System.out.println(getCells(3));
		System.out.println(getCells(4));


		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//file location 
		//File f = new File("C:\\Users\\dell\\Documents\\Book1.xlsx");
		//to read//
		//file Input Stream
		//FileInputStream stream = new FileInputStream(f);
		//Types of work books//
		//Workbook w = new XSSFWorkbook(stream);
		
		// sheet
		//Sheet s = w.getSheet("Sheet1");
		//to get the value row count in the sheet
	//	int rowscount = s.getPhysicalNumberOfRows();
		//System.out.println(rowscount);
		
//		Row r1 =s.getRow(0);
//		System.out.println(r1.getPhysicalNumberOfCells());
//		Row r2 = s.getRow(1);
//		System.out.println(r2.getPhysicalNumberOfCells());
//		Row r3 = s.getRow(2);
//		System.out.println(r3.getPhysicalNumberOfCells());
//		Row r4 = s.getRow(3);
//		System.out.println(r4.getPhysicalNumberOfCells());
//		Row r5 = s.getRow(4);
//		System.out.println(r5.getPhysicalNumberOfCells());
		
}
}
