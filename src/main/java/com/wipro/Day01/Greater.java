package com.wipro.Day01;

import java.util.Scanner;

public class Greater {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Number:");
		int n1=sc.nextInt();
		System.out.println("Enter Second Number:");
		int n2=sc.nextInt();
		
		if(n1>n2) {
			System.out.println(n1+" Number is greater");
		}else {
			System.out.println(n2+" Number is greater");
		}
		sc.close();
	}
}