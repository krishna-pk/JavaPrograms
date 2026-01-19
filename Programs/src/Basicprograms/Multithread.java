package Basicprograms;

/* normal multithreading concept */

class Printer1 extends Thread
{
	public void run() { /*
	 if we want to use thread extend it for the class you want
		and it should have run() method and in main use object of class to start thread*/
		
		for(int i=0;i<49;i++) {
		System.out.println("hi");
	}
}
}
class Printer2 extends Thread{
	public void run() {
		for(int i=0;i<56;i++) {
			System.out.println("hello");
		}
	}
}
class Printer3 extends Thread{
	public void run() {
		for(int i=0;i<45;i++) {
			System.out.println("welcome");
		}
	}
}
public class Multithread {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Printer1 p1 = new Printer1();
		Printer2 p2 =new Printer2();
		Printer3 p3=new Printer3();
		p1.join();
		p2.setPriority(10);
		p1.setPriority(2);
		p1.start();
		p2.start();
		p1.notifyAll();
		p3.start();

		

	}
}
