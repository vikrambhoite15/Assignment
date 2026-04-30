package Forloop;

public class Palimdrome_No {

	public static void main(String[] args) {
		
		// Write a Program to Check Given Number is a Palindrome or Not.
		
		int no=1441;
		int temp=no;
		int rem;
		int rev=0;
		
		while(temp!=0) {
			
			rem=temp%10;
			rev=rev*10+rem;
			temp=temp/10;
			
		}
		if(rev==no) {
			
			System.out.println("Given number is Palindrome number");
		}
		else {
			System.out.println("Given number is not Palindrome");
		}


	}

}
