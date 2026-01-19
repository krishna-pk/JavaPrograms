package Basicprograms;
import java.util.Scanner;
class LessMoneyException extends Exception{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public LessMoneyException(String msg) {
		super(msg);
	}
	public LessMoneyException() {
		super("No Money");
	}
	
}

public class Exception2{ /* when using user-defined exceptions
                                           we have to inhert the exception class*/
@SuppressWarnings("resource")
public static void main(String[] args) throws LessMoneyException {
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter your Money");
	int  money = scan.nextInt();
	try {
	if(money != 80000) {
		throw new LessMoneyException("Not Enough Money");
	}
	else {
		System.out.println("Your Allowed");
	}}
	catch(LessMoneyException e) {
		System.out.println(e);
	}
	scan.close();
}
}

