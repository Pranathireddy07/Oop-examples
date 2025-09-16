package com.codegnan.oopExample;

public class Coffee {
      String type;
      String size;
      boolean sugar;
      public Coffee(String type,String size,boolean sugar) {
    	  this.type=type;
    	  this.size=size;
    	  this.sugar=sugar;
      }
      public void displayCoffeeDetails() {
    	  System.out.println("the type: "+type);
    	  System.out.println("the size: "+size);
    	  System.out.println("the sugar: "+sugar);
      }
      
      
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Coffee c1=new Coffee("capacina","medum",true);
		Coffee c2=new Coffee("latte","small",false);
		Coffee c3=new Coffee("cold cofee","large",true);
		c1.displayCoffeeDetails();
		c2.displayCoffeeDetails();
		c2.displayCoffeeDetails();
		

	}

}
