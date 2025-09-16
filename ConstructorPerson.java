package com.codegnan.oopExample;

public class ConstructorPerson {
	 String name;
	  int age;
	  public   ConstructorPerson(String name,int age) {
		  System.out.println("constructor");
		  this.name=name;
		  this.age=age;
		  
	  }
	public static void main(String[] args) {
        ConstructorPerson p1=new ConstructorPerson("malli",24);
        System.out.println(p1.name+"--- "+p1.age);
        ConstructorPerson p2=new ConstructorPerson("ravi",26);
        System.out.println(p2.name+"--- "+p2.age);
        
        
      
        
  
	}

}
