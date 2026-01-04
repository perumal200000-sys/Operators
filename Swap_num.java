package Operators;

public class Swap_num {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		
		System.out.println("Before Swapping");
		System.out.println("A is : " +a +"B is : " + b);
		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("Aftore swapping");
		System.out.println("A is : " +a +"B is : " +b);

	}

}

