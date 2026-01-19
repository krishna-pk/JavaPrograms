package Basicprograms;

import java.util.Scanner;
public class PalindromeString {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the String to check Palindrome:");
		String str = scan.nextLine().toLowerCase();
 //  purpose of converting if in case any char are in lower or upper so that precautionly converting them
		String rev = "";
		for(int i = str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		if(str.equals(rev)) { // using equals() method  insted of == cuz '==' checks if both var points same memory location does not compare the content
			System.out.println("Yes Palindrome");
		}else System.out.println("Not a Palindrome");
		
scan.close();
	}

}
