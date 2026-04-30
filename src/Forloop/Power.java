package Forloop;

public class Power {

	public static void main(String[] args) {
		
		//Write a program to find the value of one number raised to the power of another.

		int base=5;
		int exponent=5;
		int result=1;
		
		for(int i=1;i<=exponent;i++) {
			
			result=result*base;
		}

		System.out.println(base+"^"+exponent+" = "+result);
	}

}
