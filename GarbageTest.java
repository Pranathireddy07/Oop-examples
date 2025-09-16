package com.codegnan.oopExample;

public class GarbageTest {
	protected void finalize() {
		System.out.println("garbage collector called finalized method");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   GarbageTest obj=new GarbageTest();
   obj=null;
   System.out.println("requesting garbage collection");
   System.gc();
   System.out.println("end of main");
   
	}

}
