package org.demo;

public class NewClass {
	public static void main(String[] args) {
		SingleTonMethods obj = 
				SingleTonMethods.getObject();
		
		obj.bike();
		obj.car();
		obj.bus();
		
	}

	

}
