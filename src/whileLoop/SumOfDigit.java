package whileLoop;

import java.util.Scanner;

public class SumOfDigit {

	// Find the sum of digits in a given number.

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number:- ");
		
		int n=sc.nextInt();
		int sum=0;
		
		
		while(n!=0) {
			
			int digit=n%10;
			
			sum=sum+digit;
			
			n=n/10;
			
			
		}
		
		System.err.println("Sum of digit of given number is:- "+sum);

	}

}
