package Basicprograms;

public class LL_Demo  {

	public static void main(String[] args) {

		LinkedList list1 = new LinkedList();

		list1.insertAtFront(24);
		list1.insertAtFront(56);
		list1.display();
		System.out.println("");
		list1.insertAtPosition(1, 45);
		list1.display();
	}

}
