package Forloop;

import java.util.Scanner;

public class Tables {

	public static void main(String[] args) {
		
		//  Write a program to print tables by taking user input

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter User Input:-");
		 
		int input=sc.nextInt();
		 System.out.println("-----------------");
		 
		 for(int i=1;i<=10;i++) {
			 
			 int n=i*input;
			 System.out.println(input +"X"+i+" = "+n);
		 }
	}

}
