package whileLoop;

import java.util.Scanner;

public class SumofOddNo {

	// Find the sum of odd numbers between 1 and n .

	public static void main(String[] args) {

		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the Input:- ");
		
		int n=sc.nextInt();
		int i=1;
		int sum=0;
		
		while(i<=n) {
			
			if(i%2!=0) {
				sum=sum+i;
			}
			i++;
		}
		System.err.println("Sum of Odd numbers between 1 and "+n+" = "+sum);
	}

}
