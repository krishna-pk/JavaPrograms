package Basicprograms;

class A1
{
	public void action() {
		System.out.println("A doing Job");
	}
}
class B3 extends A1
{
	public void Call() {
		System.out.println("In B class");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		B3 obj = new B3();
		obj.action();

	}

}
