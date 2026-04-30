package Forloop;

import java.util.Scanner;

public class Factorial_Value {

	public static void main(String[] args) {
		
		// Write a program to find the factorial value of any number.

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Input:-");
		
		int value=sc.nextInt();
		int mul=1;
		for(int i=1;i<=value;i++) {
			mul=mul*i;
		}
		
		System.out.println("Factorial value of "+value+"! = "+mul);

	}

}
