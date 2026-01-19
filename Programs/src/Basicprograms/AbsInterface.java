package Basicprograms;

abstract class MAIN {
 abstract void method1();
}
 class A extends MAIN{

	@Override
	void method1() {
	String name="Vijay";
	System.out.println(name);
	}
	 
 }
 class B extends MAIN{
	 void method1() {
		 String name="Ajith";
		 System.out.println(name);
	 }
 }
 public class AbsInterface{
	 public static void main(String[] args) {
		 A objj = new A();
		 B obj = new B();
		 obj.method1();
		 objj.method1();
	 }

 }