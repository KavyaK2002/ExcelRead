package org.demo;

public class SingleTonMethods {

	private static SingleTonMethods object = null;
	
	//private constructor//
	
	private SingleTonMethods() {}
	
	//singleTon Method//
	
	public static SingleTonMethods getObject() {
		if(object == null) {
			object = new SingleTonMethods();
		}
		return object;
		
	}
	
	public void bike() {
		System.out.println("Bike");
	}
	
	public void car() {
		System.out.println("Car");
	}
	
	public void bus() {
		System.out.println("Bus");
		
	}
	


}
