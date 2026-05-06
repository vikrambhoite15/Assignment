package whileLoop;

public class Greatest_Digit {

	// Find the greatest digit in a number.

	public static void main(String[] args) {

		int n=29456788;
		int maxdigit=0;
		
		while(n!=0) {
			
			int digit=n%10;
			
			if(digit> maxdigit) {
				
				maxdigit=digit;
			}
			n=n/10;
		}
		System.out.println("Greatest Digit Of Number is:- "+maxdigit);
	}

}
