package Forloop;

import java.util.Scanner;

public class Natural_No {

	public static void main(String[] args) {
		// Write a program to print all natural numbers from 1 to n (n is a user input).

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n Number:- ");

		int n=sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			System.out.println(i);
		}
	}

}
