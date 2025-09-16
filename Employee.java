package com.codegnan.oopExample;

public class Employee {
   String name;
   double basicSalary;
   //methods to set details
   public void setDetails(String n,double salary) {
	   name=n;
	   basicSalary=salary;
   }
   public double calculateHRA() {
	   return 0.20 *basicSalary;
   }
   public double calculateDA() {
	   return 0.10* basicSalary;
   }
   public double grossSalary() {
	   return  basicSalary + calculateHRA()+ calculateDA();
   }
   
   
		

		
	}


