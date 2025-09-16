package com.codegnan.oopExample;

public class EmployeeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp=new Employee();
		emp.setDetails("ravi", 10000);
		System.out.println("HR ALLOWANCE IS "+emp.calculateHRA());
		System.out.println("DA ALLOWANCE IS "+emp.calculateDA());
		double grossSalary=emp.grossSalary();
		System.out.println("EMPLOYEE NAME: "+emp.name);
		System.out.println("EMPLOYEE BASIC SALARY:  "+emp.basicSalary);
		System.out.println("GROSS SALARY:  "+emp.calculateHRA());
				

	}

}
