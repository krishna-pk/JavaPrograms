package Basicprograms;
/*static var/meth means the method or var declared as static can be accessed
 * without creating objects and accessed by class name  */

class Hello{
	static String str="Iam the Danger"; // static variable
	static void meth() {
		System.out.println("Say My Name : Hesinburg"); // static method
	}
}

public class Keyword1 {

	public static void main(String[] args) {
		
		Hello.meth();
		System.out.println("Iam not in Danger " + Hello.str);

	}

}
