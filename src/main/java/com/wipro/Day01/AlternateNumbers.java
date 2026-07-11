package com.wipro.Day01;

import java.util.Scanner;

public class AlternateNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//int n=sc.nextInt();
		
		for(int i=1;i<=100;i+=2) {
			System.out.print(i+" ");
		}
		sc.close();
	}
}
