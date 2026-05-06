package whileLoop;

import java.util.Scanner;

public class EvenNo {
    
	//  Print all even numbers between 1 to 50 using while loop.
	
	
	public static void main(String[] args) {

		int no=1;
		
		
		while(no<=50) {
			
			if(no%2==0) {
				
				System.out.println(no);
				
				
			}
			no++;
		}

	}

}
