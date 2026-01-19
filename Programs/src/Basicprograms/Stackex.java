package Basicprograms;
import java.util.Stack;
/*stack uses last in first out principle
 * LIFO*/

public class Stackex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Stack<Integer> s =new Stack<>();
s.push(45);
s.push(67);    // push() is used to insert element inside stack
s.push(5);
s.push(78);
s.push(12);

//int a=s.peek(); peek() is used to return the value of top element
System.out.println(s.peek());// prints 12 as it follows LIFO
System.out.println(s.isEmpty()); // returns boolean value by checking stack is empty or not
System.out.println(s.search(45)); // used tto search element in queue
System.out.println(s );
System.out.println(s.get(4));// used to get the element mentioned
System.out.println(s.remove(4));
//System.out.println(s.pop());
// traversing queue
System.out.println("traversing");
for(int a:s) {
System.out.println(a);
}
s.pop();// e=removes the top element(recently added element) from stack
System.out.println(s);





}

}
