package Basicprograms;

/*using runnable is using multithreading
 *  in a single class*/


public class Multithreading2 implements Runnable{
	public void run() {
		for(int a=0;a<12;a++) {
		System.out.println("this is in run method");
	}}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Multithreading2 obj1 = new Multithreading2();
	Thread task =new Thread (obj1);
	task.start();

	}

}
