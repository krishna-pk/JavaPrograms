package Basicprograms;

import java.util.Stack;

public class validparenthsis {
	public static  boolean isValid(String s) {
	    Stack<Character> stack = new Stack<>();
	    for (char c : s.toCharArray()) { // toCharArray() is a String class method  used to convert given string into char array
	        if (c == '(') stack.push(')');
	        else if (c == '{') stack.push('}');
	        else if (c == '[') stack.push(']');
	        else if (stack.isEmpty() || stack.pop() != c) 
	        	return false;
	    }
	    return stack.isEmpty();
	}

public static void main(String[] args) 
{
	System.out.println(isValid("[{()}]"));
	System.out.println(isValid("[{(}]"));
	System.out.println(isValid("{}"));
	}
}
