package whileLoop;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// write a program to reverse the number.
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Input: ");
		int no=sc.nextInt();
		
		int rem;
		int rev=0;
		while(no!=0) {
			
			rem=no%10;
			rev=rev*10+rem;
			no=no/10;
		}
		System.out.println("Reverse Number:- "+ rev);
	}

}
