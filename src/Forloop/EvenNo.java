package Forloop;

public class EvenNo {

	public static void main(String[] args) {
		
		//  Write a program to print all even numbers between 1 to 100 using if condition.
		
		//1.using if condition


		for(int i=1;i<=100;i++) {
			
			if(i%2==0) {
				System.out.println(i);
			}
		}
		
		//2.without if condition
		
		//for(int i=2;i<=100;i+=2) {
			
			//System.out.println(i);
		//}
	}

}
