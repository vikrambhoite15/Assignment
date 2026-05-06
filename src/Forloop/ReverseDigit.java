package Forloop;

import java.util.Scanner;

public class ReverseDigit {

	public static void main(String[] args) {
		
		// write a program to reverse the given Digits.
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number:- ");
		
		int no=sc.nextInt();
		int rem;
		int rev=0;
		
		while(no!=0) {
			
			rem=no%10;
			rev=rev*10+rem;
			no=no/10;
			
		}

		System.err.println("Reverse Digit is:- "+rev);

	}

}
