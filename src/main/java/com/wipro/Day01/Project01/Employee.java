package com.wipro.Day01.Project01;

public class Employee {
    public static void main(String[] args) {
        // Check if empid is passed
        if (args.length == 0) {
            System.out.println("Please provide an employee id.");
            return;
        }

        int empId = Integer.parseInt(args[0]);

        int[] empNo = {1001, 1002, 1003, 1004, 1005, 1006, 1007};
        String[] empName = {"Ashish", "Sushma", "Rahul", "Chahat", "Ranjan", "Suman", "Tanmay"};
        String[] dept = {"R&D", "PM", "Acct", "Front Desk", "Engg", "Manufacturing", "PM"};
        char[] desigCode = {'e', 'c', 'k', 'r', 'm', 'e', 'c'};
        int[] basic = {20000, 30000, 10000, 12000, 50000, 23000, 29000};
        int[] hra = {8000, 12000, 8000, 6000, 20000, 9000, 12000};
        int[] it = {3000, 9000, 1000, 2000, 20000, 4400, 10000};

        char[] desigCodes = {'e', 'c', 'k', 'r', 'm'};
        String[] designations = {"Engineer", "Consultant", "Clerk", "Receptionist", "Manager"};
        int[] da = {20000, 32000, 12000, 15000, 40000};

        int index = -1;
        for (int i = 0; i < empNo.length; i++) {
            if (empNo[i] == empId) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("There is no employee with empid : " + empId);
        } else {
            String designation = "";
            int daValue = 0;
            switch (desigCode[index]) {
                case 'e': designation = "Engineer"; daValue = 20000; break;
                case 'c': designation = "Consultant"; daValue = 32000; break;
                case 'k': designation = "Clerk"; daValue = 12000; break;
                case 'r': designation = "Receptionist"; daValue = 15000; break;
                case 'm': designation = "Manager"; daValue = 40000; break;
            }

            int salary = basic[index] + hra[index] + daValue - it[index];

            System.out.println("Emp No.\tEmp Name\tDepartment\tDesignation\tSalary");
            System.out.println(empNo[index] + "\t" + empName[index] + "\t" + dept[index] + "\t" + designation + "\t" + salary);
        }
    }
}

