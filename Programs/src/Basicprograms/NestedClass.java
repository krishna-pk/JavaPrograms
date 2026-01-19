package Basicprograms;
class Outer{ // cannot use the static key word
	int a = 10;
	
	public void Dispaly(int num) {
		System.out.println(" the outer class value "+ num +" a = "+a);
	}
	class Inner{ // can be used static key word only for inner class
		public void DisplayInner() {
			System.out.println("Inside the inner Class");
		}
	}
}

public class NestedClass {

	public static void main(String[] args) {
     Outer obj = new Outer(); // creating of obj for outer class
     obj.a=56;
     obj.Dispaly(50);
     Outer.Inner inr = obj.new Inner();
     inr.DisplayInner();

	}

}
