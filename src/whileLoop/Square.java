package whileLoop;

public class Square {

	//Print the square of all numbers from 1 to 10.

	public static void main(String[] args) {
		
		int i=1;
		
		while(i<=10) {
			
			int sq=i*i;
			System.out.println(i+"^2= "+sq);
			i++;
		}

	}

}
