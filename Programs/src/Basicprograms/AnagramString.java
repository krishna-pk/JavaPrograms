package Basicprograms;

import java.util.Arrays;
import java.util.Scanner;

public class AnagramString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("ENTER THE TWO STRINGS:");
		String s1 = scan.nextLine();
		String s2 = scan.nextLine();
		if(isAnagram(s1,s2)) {
			System.out.println("The Strings Are Anagram");
		}
		else System.out.println("NOT ANAGRAM");
scan.close();
	}
public static boolean isAnagram(String s1,String s2) {
	
	if (s1.length() != s2.length()) return false;
	
	char[] c1 = s1.toCharArray();
	char[] c2 = s2.toCharArray();
	
	Arrays.sort(c1);
	Arrays.sort(c2);
	
	return Arrays.equals(c1,c2);
	
}
}
