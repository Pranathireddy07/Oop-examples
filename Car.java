package com.codegnan.oopExample;

public class Car {
  String brand;
  String model;
  int year;
  public Car( String brand,String model,int year) {
	  this.brand=brand;
	  this.model=model;
	  this.year=year;

  }
  public Car( Car anotherCar) {//copy constructor
	  this.brand=brand;
	  this.model=model;
	  this.year=year;
  }
  public Car() {// default constructor
	  
  }
  public void displayCarDetails() {
	  System.out.println("Car brand:"+brand);
	  System.out.println("Car model:"+model);
	  System.out.println("Car year:"+year);
  }
	public static void main(String[] args) {
	
    Car defaultCar=new Car();
    defaultCar.displayCarDetails();
    Car parameterizedConstructor=new Car("honda","carmy",1980);
    parameterizedConstructor.displayCarDetails();
    System.out.println("copy constuctor");
    Car CopyCar=new Car(parameterizedConstructor);
    	CopyCar.displayCarDetails();
;    
	}

}
