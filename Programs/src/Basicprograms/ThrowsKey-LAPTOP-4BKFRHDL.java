package Basicprograms;

class method1{
	 void meth() throws ArithmeticException{
		 int m=10/0;
		 System.out.println(m);
	}
}
public class ThrowsKey {
	public static void main(String[] args) {
 method1 dk = new method1();
 try {
	 dk.meth();
 }
 catch(ArithmeticException e) {
	 System.out.println(e);
}
}
}