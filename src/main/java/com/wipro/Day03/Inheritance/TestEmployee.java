package com.wipro.Day03.Inheritance;

public class TestEmployee {
	public static void main(String[] args) {
        Employee emp = new Employee("Alice Johnson", 55000.0, 2018, "NI12345");

        // Print details
        System.out.println(emp.toString());

        // Example of using setters
        emp.setAnnualSalary(60000.0);
        emp.setYearStarted(2019);

        System.out.println("Updated Employee: " + emp);
    }
}
