package whileLoop;

import java.util.Scanner;

public class Cube {

	// Print the cube of all numbers from 1 to n (user input).

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the Input:- ");
		
		int n=sc.nextInt();
		int i=1;
		System.out.println("------------------");
		while(i<=n) {
			
			int cube=i*i*i;
			
			System.out.println(i+"^3 = "+cube);
			i++;
			
		}
	}

}
