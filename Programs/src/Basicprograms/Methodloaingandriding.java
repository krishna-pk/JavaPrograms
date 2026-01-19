package Basicprograms;


class ABC{
	void method1(int a, int b) {
		System.out.println("sum="+(a+b));
	}
	void method1(double a,double b,double c) { // method over loading
		System.out.println(a+b+c);
	}
	void method2() {
		System.out.println("this is krishna");
	}}
	class DEF{
	void method2(){
		System.out.println("this is jana");  //this is overridding can be done in another class
	}
}

public class Methodloaingandriding {
	public static void main(String[] arsg) {
		ABC a = new ABC();
		DEF b = new DEF();
		a.method1(22,4);
		a.method1(0.57,4.11,7.454);
		a.method2();
		b.method2();
	}
}
//overridding can done in diff class while overloading can be done in same class 
