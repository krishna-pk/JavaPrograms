package Basicprograms;
import java.util.*;

public class MergingStringAlternatively {
	public static String  mergeString(String s1,String s2) {
		StringBuilder s = new StringBuilder();
		int i=0,j=0;
		while(i<s1.length() || j<s2.length()) {
			if(i<s1.length()) {
				s.append(s1.charAt(i++));
			}if(j<s2.length()) {
				s.append(s2.charAt(j++));
			}
		}
		return s.toString();
	}

	public static void main(String[] args) {
		   Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Strings :");
	String s1 = sc.nextLine(),s2=sc.nextLine();
	String result = mergeString(s1,s2);
	System.out.println(result);

	}

}

