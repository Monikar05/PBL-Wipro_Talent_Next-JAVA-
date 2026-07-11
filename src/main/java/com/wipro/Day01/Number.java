package com.wipro.Day01;

import java.util.Scanner;

public class Number {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		
		int Number=sc.nextInt();
		if(Number>0) {
			System.out.println(Number+" "+"Number is Positive");
		}
		else if(Number<0) {
			System.out.println(Number+" "+"Number is Negative");
		}else {
			System.out.println(Number+" "+"Number is 0");
		}
		sc.close();
	}
}