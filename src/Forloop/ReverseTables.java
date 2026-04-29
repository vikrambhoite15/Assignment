package Forloop;

import java.util.Scanner;

public class ReverseTables {

	public static void main(String[] args) {
		
		// Write a program to print reverse tables by taking user input
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter Input:-");
		
		int input=sc.nextInt();
		System.out.println("-------------");
		
		for(int i=10;i>=1;i--) {
			
			int n=i*input;
			
			System.out.println(input+"x"+i+" = "+n);
		}

	}

}
