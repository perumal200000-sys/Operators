package Operators;

import java.util.Scanner;

public class Check_num {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first number : ");
		int num1 = sc.nextInt();
		
		if( num1 > 0 ) {
		System.out.println("Num1 is Positive");
	    }else if(num1 < 0) {
	    	System.out.println("Num is Negative");
	    }else if(num1==0) {
	    	System.out.println("Num is 0");
	    }
		sc.close();
	}

}
