//Circular Singly Linked List
class Node{
	Node next = null;
	int data;
	Node(int data){
		this.data = data;
	}
}
class LinkedList{
	Node head = null;
	void addFirst(int data){
		Node newNode = new Node(data);
		if(head == null){
			head = newNode;
		}
		else{
			newNode.next = head;
			head = newNode;

		}
	}
	void addLast(int data){
		
		Node newNode = new Node(data);
		if(head == null){
			head = newNode;
			newNode.next = head;
		}
		else{
			Node temp = head;
			while(temp.next != null){
				temp = temp.next;
			}
			temp.next = newNode;
			newNode.next = head;
		}
	}
	int count1(){
		Node temp = head;
		int count = 0;
		while(temp.next != head){
			count++;
			temp = temp.next;
		}
		return count+1;


	}

	void addAtPos(int data, int pos){
		
		if(pos<= 0 || pos > count1() + 1){
			System.out.println("invalid");
		}
		else  if(count1() == 1){

			addFirst(data);
		}
		else  if(count1() == pos){
			addLast(data);
		}
		else{
			Node newNode = new Node(data);
		        Node temp = head;
			while(pos-2 != 0){
				temp = temp.next;
				pos--;
			}
			newNode.next = temp.next;
			temp.next = newNode;
		}
	}
	void deleteFirst(){
		if(head == null){
			System.out.println("empty");
		}
		else if(count1() == 1){
			head = null;
		}
		else{
			Node temp = head;
			while(temp.next != head){
				temp = temp.next;
			}
			head = head.next;
			temp.next = head;

		}
	}
	void deleteLast(){
		if(head == null){
			System.out.println("empty");
		}
		else if(count1() == 1){
			head = null;
		}
		else {
			Node temp = head;
			while(temp.next.next!= head){
				temp = temp.next;
			}
			temp.next = head;
		}


	}
	void deleteAtPos(int pos){


		if(pos<= 0 || pos > count1()){
			System.out.println("invalid");
		}
		else  if(count1() == 1){

			deleteFirst();
		}
		else  if(count1() == pos){
			deleteLast();
		}
		else{
		
		        Node temp = head;
			while(pos-2 != 0){
				temp = temp.next;
				pos--;
			}
			temp.next = temp.next.next;
		}

	}
	void printLinkedList(){
		if(head == null){
			System.out.println("empty");
		}
		else{
			Node temp = head;
			while(temp.next!= head){
				System.out.print(temp.data+ "->");
				temp = temp.next;
			}
        	System.out.println(temp.data);
		}			
	}
}
class Client{
	public static void main(String[] args){
		LinkedList ll = new LinkedList();
		ll.addFirst(34);
		ll.addFirst(35);
		ll.addFirst(45);
		ll.addFirst(93);
		ll.addFirst(89);
		ll.addLast(60);
		ll.printLinkedList();
		ll.addAtPos(10,3);
		ll.printLinkedList();
		ll.deleteFirst();
		ll.printLinkedList();
		ll.deleteLast();
		ll.printLinkedList();
		ll.deleteAtPos(2);
		ll.printLinkedList();
	}
}
