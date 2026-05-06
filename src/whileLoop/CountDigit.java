package whileLoop;

import java.util.Scanner;

public class CountDigit {

	// write a program to find out no. of digit of user given number.
	
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Input:- ");
		
		int no=sc.nextInt();
		int count=0;
		
		while(no!=0) {
			no=no/10;
			count++;
		}
		System.err.println("Given number of Digit is:- "+count);
	}

}
