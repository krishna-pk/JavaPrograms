package Basicprograms;

public class OwnLinkedList {
	Node head = null;
	class Node
	{
	int data;
	Node next;

public Node(int data){
	this.data = data;}
	
}
public void insertFront(int data) {
	Node newNode = new Node(data);
	if (head == null) {
		head = newNode;
	}
	else {
		newNode.next = head;
		head = newNode;
	}
}
public void Append(int data) {
	Node newNode = new Node(data);
	if (head == null) {head = newNode;}
	Node temp = head;
	while(temp.next != null) {
		temp = temp.next;
	}
	temp.next = newNode;
}
public void insertAtPosition(int pos,int data) {
	Node newNode = new Node(data);
	if(pos == 0) insertFront(data); return ;
	
	
}
}
