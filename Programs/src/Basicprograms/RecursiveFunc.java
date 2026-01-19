package Basicprograms;

import java.util.Scanner;

public class RecursiveFunc {
 public static void main(String[] args) {
		try (Scanner scan = new Scanner(System.in)) {
		System.out.println("enter number to find factorial:");
		 int num = scan.nextInt();
		 
			int result= factorial(num);
			System.out.println("the factorial of "+num+" is "+result);
	 }
				
	}
	public static int factorial(int n) {
		if(n == 1){
			return 1;
		}
		else {
			return n*factorial(n-1);
		}
	}

}

