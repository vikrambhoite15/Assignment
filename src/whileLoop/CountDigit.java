package whileLoop;

import java.util.Scanner;

public class CountDigit {

	public static void main(String[] args) {
		// write a program to find out no. of digit of user given number.
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Input:- ");
		
		int no=sc.nextInt();
		int count=0;
		
		while(no!=0) {
			no=no/10;
			count++;
		}
		System.out.println("Entered Number of Digit:- "+count);
	}

}
