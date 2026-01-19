package Basicprograms;
import java.util.Scanner;
class LessMoneyException extends Exception{
	public LessMoneyException(String msg) {
		super(msg);
	}
	public LessMoneyException() {
		super("No Money");
	}
	
}

public class Exception2{ /* when using user-defined exceptions
                                           we have to inhert the exception class*/
public static void main(String[] args) throws LessMoneyException {
	Scanner scan = new Scanner(System.in);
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
}
}

