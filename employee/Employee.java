package com.codegnan.javaapp11022026.employee;

public class Employee {
	int employee;
	String firstName;
	String lastName;
	String dateOfJoining;
	String emailAddress;
	String mobileNumber;

	public Employee(int employee,String firstName,String lastName,String dateOfJoining,String emailAddress,String mobileNumber) {
		this.employee=employee;
		this.firstName=firstName;
		this.lastName=lastName;
		this.dateOfJoining=dateOfJoining;
		this.emailAddress=emailAddress;
		this.mobileNumber=mobileNumber;
	}
	
	public Employee(int employee,String firstName,String lastName) {
		this.employee=employee;
		this.firstName=firstName;
		this.lastName=lastName;
		
	}
	
	public Employee(String firstName,String secondName) {
		
		this.firstName=firstName;
		this.lastName=lastName;
		
	}
	
	public Employee(int employee,String firstName,String lastName,String dateOfJoining) {
		this.employee=employee;
		this.firstName=firstName;
		this.lastName=lastName;
		this.dateOfJoining=dateOfJoining;
		
	}
	public Employee() {
		
	}
	
	public void employeeDetails() {
		System.out.println("employee id :"+employee);
		System.out.println("employee firstNAme :"+firstName);
		System.out.println("employee lastNAme :"+lastName);
		System.out.println("employee date of joining :"+dateOfJoining);
		System.out.println("employee email address :"+emailAddress);
		System.out.println("employee mobile number :"+mobileNumber);
		
	}

	public int getEmployee() {
		return employee;
	}

	public void setEmployee(int employee) {
		this.employee = employee;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getDateOfJoining() {
		return dateOfJoining;
	}

	public void setDateOfJoining(String dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	
	
	
	
	
	
	
}
