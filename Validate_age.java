package Operators;

import java.util.Scanner;

public class Validate_age {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your age : ");
		int age = sc.nextInt();
		
		if( age >= 18 && age <= 60) {
			System.out.println("Age Valid");
		}else {
			System.out.println("Age Inavalid");
		}
		sc.close();
	}

}
