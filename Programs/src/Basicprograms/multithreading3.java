package Basicprograms;

/*this is another ex of runnable using one or more 
 * run() inside a class*/




public class multithreading3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable task1= new Runnable(){
		public void run() {
			System.out.println("hello task 1");
		}};
		Runnable task2=new Runnable() {
			public void run() {
				System.out.println("hello task 2");
			}
		};
		Thread t1 =new Thread(task1);
		Thread t2=new Thread(task2);
		t1.start();
		t2.start();
		

	}

}
