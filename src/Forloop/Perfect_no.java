package Forloop;

import java.util.Scanner;

public class Perfect_no {

	// write a program to find the given number is perfect no or not.

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number:- ");
		int n=sc.nextInt();
		int sum=0;
		
		for(int i=1;i<n;i++) {
			
			if(n%i==0) {
				
				sum=sum+i;
			}
		}
		if(sum==n) {
			
			System.out.println("Given Number is perfect number");
			
		}
		else {
			System.err.println("Given Number is not perfect number");
		}
		
		
	}

}
