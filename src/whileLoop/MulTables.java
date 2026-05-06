package whileLoop;

public class MulTables {

	//Print the multiplication table of a number (e.g. 7) up to 10.

	public static void main(String[] args) {

		int i=1;
		int num=7;
		
		while(i<=10) {
			
			int mul=num*i;
			System.out.println(num+"X"+i+" = "+mul);
			i++;

	}
	}
}
