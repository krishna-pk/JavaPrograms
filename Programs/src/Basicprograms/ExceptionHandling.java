package Basicprograms;

import java.util.*;

public class ExceptionHandling {

	public static void main(String[] args) {
		try(Scanner scan = new Scanner(System.in)){
			System.out.println("Enter the values:");
			float num1 = scan.nextFloat();
			float num2 = scan.nextFloat();
			float div = num1/num2;
			System.out.println(div);
}
		catch(ArithmeticException e) { 
			
			/* here we have using float data type for division 
		so result will infinity this block doesn't catch error as if num2=0
		 if we use int then it will works*/
			
			System.out.println("enter a non zero term");
		}
		catch(InputMismatchException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("THIS WILL ALWAYS EXECUTED,NO MATTER WHT ERR CAUGHT ");
		}

	}

}
