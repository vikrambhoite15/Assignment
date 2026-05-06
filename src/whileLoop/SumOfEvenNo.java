package whileLoop;

import java.util.Scanner;

public class SumOfEvenNo {

	// Find the sum of even numbers from 1 to n .

	
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n Value:- ");
		
		int n=sc.nextInt();
		int i=1;
		int sum=0;
		
		while(i<=n) {
			
			if(i%2==0) {
				
				sum=sum+i;
			}
			i++;
		}
		
		System.err.println("Sum of Even number from 1 to "+n+" = "+sum);
	
	}

}
