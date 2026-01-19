package Basicprograms;
class Parent
{
	int num ;
	String Name;
	
	Parent(String Name,int num)
	{
		this.Name = Name;
		this.num = num;
		
	}
	public void Say()
	{
		System.out.println("Inside the Parent"+Name + num);
	}
	
}
class Child1 extends Parent
{
	Child1(String Name, int num) {
		super(Name, num);
	}

	public void Display() {
		System.out.println("Inside Child1 class"+Name + num);
	}
}
class Child2 extends Parent
{
	Child2(String Name, int num) {
		super(Name, num);
	}

	public void Display2()
	{
	System.out.println("Inside the Child2 Class"+Name + num);	
	}
}
class Child3 extends Child1
{
	Child3(String Name, int num) {
		super(Name, num);
	}

	public void Display3() {
		System.out.println("Inside the child 3"+Name + num);
	}
}

public class HybridInheritance {

	public static void main(String[] args) {
		Child3 c3 = new Child3("Ajay",89);
		Child2 c2 = new Child2("Dhoni",7);
c3.Say();
c3.Display();
c3.Display3();
c2.Display2();
	}

}
