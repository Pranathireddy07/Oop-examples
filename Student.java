package com.codegnan.oopExample;

public class Student {
  String name;
  int[] marks;
  
	public Student(String n, int[] m) {
	name = n;
	marks = m;
}
 public int calculateTotal() {
		int total=0;
		for(int mark:marks) {
			total=total+mark;
		}
		return total;
 }
	
	public double  calculateAverage() {
		 int total= calculateTotal();
		 return (double) total/marks.length;
		
	}
	public void displayDetails() {
		System.out.println("student marks: "+name);
		System.out.println("total marks: "+calculateTotal());
		System.out.println("äverage marks"+calculateAverage());
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   int[] marks= {78,89,87,67,90};
   Student s1=new Student("quity",marks);
   s1.displayDetails();
	

}
}