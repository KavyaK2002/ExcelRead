package org.demo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class JavaClass {
	public static void main(String[] args) throws IOException {
		//file location 
		File f = new File("C:\\Users\\dell\\Documents\\Book1.xlsx");
		//to read//
		//file Input Stream
		FileInputStream stream = new FileInputStream(f);
		//Types of work books//
		Workbook w = new XSSFWorkbook(stream);
		
		// sheet
		Sheet s = w.getSheet("Sheet1");
		//row
		Row r = s.getRow(0);
		Row r1 = s.getRow(1);
		//cell
		Cell c = r.getCell(0);
		Cell c1 = r.getCell(1);
		System.out.println(c);
		System.out.println(c1);
	}

}
