package Basicprograms;
class Outer2{
	public void Show() {
		System.out.println("Outer  Class");
	}

	public void Dispaly() {
		
		
	}
}

public class AnonymousInnerClass {

	public static void main(String[] args) {
     Outer2 obj = new Outer2() {
    	public void Show() {
    		System.out.println("Inside Inner Class"); 
    		/* anonymous inner class means we dont have
    		to use class key word and the method can be overridden*/ /*is a kind of method overridding*/
    	}
    	public void Dispaly() {
    		System.out.println("Hello,Inside");
    	}
     };
     obj.Show();
     obj.Dispaly();
	}

}
