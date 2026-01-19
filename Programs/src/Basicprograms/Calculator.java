package Basicprograms;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("+\n-\n/\n*\n%\n\nEnter opreation:");

char choice=scan.next().charAt(0); /*this takes as string so charAt(0) gives the very first element
which is character*/
double num1,num2;
System.out.println("Enter the number 1:");
num1=scan.nextDouble();
System.out.println("Enter the Number 2:");
num2=scan.nextDouble();

switch(choice) {
case '+':
	System.out.println("SUM="+(num1+num2));
	break;
case '-':
	System.out.println("DIFF="+(num1-num2));
	break;
case '*':
	System.out.println("PROD="+(num1*num2));
	break;
case '/':
	if(num2 != 0) {
	System.out.println("DIV="+(num1/num2));}
	else {
		System.out.println("enter non zero term");
	}
	break;
case '%':
	System.out.println("MOD="+(num1%num2));
	break;
default:
	System.out.println("INVALID");
}
scan.close();
	}}

