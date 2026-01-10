
class Node{
	Node prev = null;
	int data;
	Node next = null;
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
		       Node temp = head;
		       newNode.next = head;
		       head = newNode;
		       head.next.prev = head;
	       }
       }
       void addLast(int data){
		Node newNode = new Node(data);
		if(head == null){
			head = newNode;
			

		}
		else{

			Node temp = head;
			while(temp.next!= null){
				temp = temp.next;
			}
			temp.next = newNode;
			newNode.prev = temp;

		}


       }
       void addAtPos(int pos , int data){

		if(pos <= 0 || pos > countNode() + 1){
			System.out.println("Invalid position");

		}
		else if(countNode() == 1){
			addFirst(data);
		}
		else if(pos == countNode() + 1 ){
			addLast(data);

		}
		else{
			Node newNode = new Node(data);
			Node temp = head;
			while(pos - 2 != 0){
				temp = temp.next;
				pos--;
			}
			newNode.next = temp.next;
			temp.next = newNode;
			newNode.prev = temp;
			newNode.next.prev = newNode;

		}



       }
       void deleteFirst(){
        if(head == null){

		System.out.println("empty");
	}
	else if(countNode() == 1){
		head = null;


	}
	else{
		head = head.next;
		head.prev = null;

       }
       }
       void deleteLast(){
		Node temp = head;
		while (temp.next.next != null){
			temp = temp.next;
		}
		temp.next.prev = null;
		temp.next = null;


       }
       void deleteAtPos(int data , int pos){
		Node temp = head;
		if(pos <= 0 || pos > countNode()){
			System.out.println("invalid position");

		}
		else if(pos == 1){
			deleteFirst();
		}
		else if(pos == countNode()){
			deleteLast();
		}
		else{

			
			while(pos - 2 != 0){
				temp = temp .next;
				pos--;
			}
			temp . next = temp.next.next;
			temp.next.prev = temp;

		}


       }

       void printLinkedList(){

		Node temp = head;
		while(temp.next != null){

			System.out.print(temp.data + "->");
			temp= temp.next;
				
		}
			System.out.println(temp.data);
				
       }
       int countNode(){

		int count =0;
		Node temp = head;
		while (temp != null){
     			count++;
			temp = temp.next;
		}
		return count;

       }
}
class Client{
        public static void main(String[] args){
		
		LinkedList ll = new LinkedList();
		System.out.println("add first:");
		ll.addFirst(50);
		ll.addFirst(40);
		ll.addFirst(30);
		ll.addFirst(20);
		ll.addFirst(10);
		ll.printLinkedList();
		System.out.println("count node");
	         int count = ll.countNode();
		 System.out.println("count is :" + count);
		ll.addAtPos(3,70);
		ll.printLinkedList();
	        ll.deleteFirst(); 
		ll.printLinkedList();
		ll.deleteLast();
		
		ll.printLinkedList();

		ll.deleteAtPos(80 , 2);
		ll.printLinkedList();

	}

}


