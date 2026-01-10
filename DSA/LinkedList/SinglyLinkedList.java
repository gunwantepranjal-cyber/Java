class Node{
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
                     newNode.next = head;
		     head = newNode;


		}



	    }
	    void printLinkedList(){
             if(head == null){

			System.out.println("LinkedList is empty");
	     }
	     else{

             Node temp = head;
	     
	     while(temp.next !=  null){
 		System.out.println(temp.data);
		temp = temp.next;

	     }
	     System.out.println(temp.data);
		     
	     }


	    }
	    void addLast(int data){
		    Node newNode = new Node(data);
		    if(head == null){
			    System.out.println("linked list is empty");
		    }
		    else{
			    Node temp = head;
			    while(temp.next!=null){
				    temp = temp.next;
			    }
			    temp.next = newNode;
		    }
	    }
	    int count(){
                    Node temp = head;
		    int count = 0;
		    while(temp.next!=null){
			    count++;
			    temp = temp.next;
		    }
		    return count+1;
	    }
	    void addAtPos(int pos , int data){

		if(pos <= 0 || pos > count()+1){
 			System.out.println("wront input for position");

		}
		if(pos == 1){
			addFirst(data);
		}
		else if(pos == count()+1){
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
		}



	    }
	    void deleteFirst(){
              if(head == null){
		      System.out.println("linked list is empty");
	      }
	      else{
		      head = head.next;
	      }
	    }
	    void deleteLast(){
             
		    
		    if(head == null){
			    System.out.println("linked list is empty");
		    }
		    if(count() == 1){
			    head = null;
		    }
		    else{
			    Node temp = head;
			    while(temp.next.next!=null){
				    temp = temp.next;
			    }
			    temp.next = null;
		    }

	    }
	    void deleteAtPos(int pos){
		
		if(pos <= 0 || pos > count()){
 			System.out.println("wront input for position");

		}
		if(pos == 1){
			deleteFirst();
		}
		else if(pos == count()){
		 deleteLast();	
		}
		else{

			
			Node temp = head;
			while(pos - 2 != 0){

				temp = temp.next;
				pos--;
			}
			temp.next = temp.next.next;

	    }
	    }



}
class Client{

	public static void main(String[] args){
           LinkedList ll = new LinkedList();
	   ll.addFirst(10);
 	   ll.addFirst(20);
	   ll.addFirst(30);
           ll.printLinkedList();
	   System.out.println("add last");
	   ll.addLast(70);
	   ll.printLinkedList();
	   System.out.println("add at pos");
           ll.addAtPos(2,90);
	   ll.printLinkedList();
	   System.out.println("deltefirst");
	   ll.deleteFirst();
	   ll.printLinkedList();
	   
	   System.out.println("delte last");
	   ll.deleteLast();
	   ll.printLinkedList();

	   System.out.println("delte at pos");
	   ll.deleteAtPos(2);
	   ll.printLinkedList();
	}
}
