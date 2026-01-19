package Basicprograms;

public class LinkedList {
	
	Node head; // defining a pointer head it points the first node (used to identify the the first node)
 
	
// defining a Node Structuer it has data and next pointer holds the address of nxt node
	class Node
	{
		int data;
		Node next;
		Node(int value)// the call comes and value is assinged to data and next is null (just creating node)
		{
			data = value;
			next = null;
		}
	} 
	LinkedList(){
		head = null;
	}
	public void insertAtFront(int value) {
		Node newNode = new Node(value); // calling the constructor with the value passed
		if(head == null) // if list is empty this block gets executed
		{
			head = newNode;
		}
		/*if not then there may be already a node so head holdes the prev node address
		 * assign that to newNode.next and reassign head to the newNode
		 */
		else {
			newNode.next = head;
			head = newNode;	
			}
	}
	public void display() { // traverse the linkedList
		// assgining head to temp pointer
		Node temp = head;
		// runs until the temp is null means the temp will move to next after printing one value node
		while(temp!= null) {
			System.out.print(temp.data+" ");
			temp = temp.next; // this line will cause the jump from one node to another
		}
	}
	public void insertAtPosition(int pos ,int value) {
		if(pos == 0) { //checking if pos =0 the we have to insert at front so we call insertfront method and exit 
			insertAtFront(value);
			return;
		}
		Node newNode = new Node(value); // calling Node constructor with value
		Node temp = head; // assgin head to temp pointer  
		// this loop will move the temp to 
		for(int i = 0;i < pos-1;i++) {
			temp = temp.next;  // holds the address of  node which is 
			if(temp == null) {
				throw new IllegalArgumentException();
			}
		}
		newNode.next = temp.next;
		temp.next = newNode;	
	}
	public void deleteAtPos(int pos) {
		if(head == null) {
			throw new IndexOutOfBoundsException();
		}
		 Node temp = head;
		 Node prev = null;
		 for(int i = 0;i<pos;i++) {
			 prev = temp;
			 temp = temp.next;
			 
		 }
	}
}
