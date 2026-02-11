package com.codegnan.javaapp11022026.program;
import com.codegnan.javaapp11022026.employee.Employee;


public class MainProgram  {
	public static void main(String[] args) {
	Employee emObj = new Employee();
	
	Employee emObj3= new Employee(1,"akshay","chowdary","10-02-2026","akshay@gamil.com","7993924555");
	emObj3.employeeDetails();
	
	System.out.println();
	Employee emObj2 = new Employee();
	emObj.setEmployee(1);
	emObj.setFirstName("akshay");
	emObj.setLastName("chowdary");
	emObj.setDateOfJoining("10-02-2020");
	emObj.setEmailAddress("akshay@gmail.com");
	emObj.setMobileNumber("1123456789");
	
	System.out.println("Employee id: "+emObj.getEmployee());
	System.out.println("Employee first Name: "+emObj.getFirstName());
	System.out.println("Employee last NAme: "+ emObj.getLastName());
	System.out.println("Employee date of joining: "+emObj.getDateOfJoining());
	System.out.println("Employee email address: "+ emObj.getEmailAddress());
	System.out.println("Employee mobile number: "+emObj.getMobileNumber());
	
	System.out.println();
	System.out.println("Employee id: "+emObj.getEmployee());
	System.out.println("Employee first Name: "+emObj.getFirstName());
	System.out.println("Employee last NAme: "+ emObj.getLastName());
	System.out.println();

	System.out.println("Employee first Name: "+emObj.getFirstName());
	System.out.println("Employee last NAme: "+ emObj.getLastName());
	System.out.println();

	System.out.println("Employee id: "+emObj.getEmployee());
	System.out.println("Employee first Name: "+emObj.getFirstName());
	System.out.println("Employee last NAme: "+ emObj.getLastName());
	System.out.println("Employee date of joining: "+emObj.getDateOfJoining());
	
	
	
	}
}
