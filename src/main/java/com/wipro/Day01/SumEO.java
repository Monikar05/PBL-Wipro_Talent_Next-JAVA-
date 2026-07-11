package com.wipro.Day01;

import java.util.Scanner;

public class SumEO {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number 1");
		int n1=sc.nextInt();
		System.out.println("Enter number 2");
		int n2=sc.nextInt();
		int sum=0;
		sum=n1+n2;
		System.out.println(" Sum: "+sum);
		if(sum%2==0){
			System.out.println("Sum is Even");
		}else {
			System.out.println("Sum is odd");
		}
		sc.close();
	}
}
