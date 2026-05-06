package dataType_method;

import java.util.Scanner;

public class SimpleInterest {
	
	public void calculateSimpleInterest() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Principle:- ");
		
		double p=sc.nextDouble();
		
		System.out.println("Enter Rate Of Interest:- ");
		double i=sc.nextDouble();
		
		System.out.println("Enter Time(in years):- ");
		double t=sc.nextDouble();
		
		double interest=(p*i*t)/100;
		
		System.out.println("--------------------------");
		System.err.println("Simple Interest= "+interest);
	}
	public static void main(String[] args) {
		
		SimpleInterest sr=new SimpleInterest();
		sr.calculateSimpleInterest();
		
	}

}
