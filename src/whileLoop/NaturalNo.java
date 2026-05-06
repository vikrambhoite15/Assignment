package whileLoop;

import java.util.Scanner;

public class NaturalNo {

	// Print the first n natural numbers.

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Input:- ");
		
		int n=sc.nextInt();
		int i=1;
		
		while(i<=n) {
			
			System.out.println(i);
			i++;
			}
		}

		
	}


