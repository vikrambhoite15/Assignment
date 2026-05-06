package whileLoop;

public class OddNo {

	public static void main(String[] args) {
		
		//  Print all odd numbers between 1 to 50 using while loop.
		// 

		int no=1;
		
		while(no<=50) {
			
			if(no%2!=0) {
				
				System.out.println(no);
				
			}
			no++;
		}

	}

}
