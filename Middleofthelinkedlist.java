package Singlylinkedlistpracticequestions;
public class Middleofthelinkedlist {
	private Node head=null;
	private Node tail=null;
	 private class Node{
		 int data;
		 Node next;
		 public Node(int data) {
			 this.data=data;
		 }
	 }
	 public void addnodeatend(int data) {
		 Node newnode=new Node(data);
		 if(head==null) {
			 head=tail=newnode; 
		 }
		 else {
			 tail.next=newnode;
			 tail=newnode;
			 
		 }
	 }
	 public Node middlefind(Node head) {
//		 int length=0;                  
//		 Node temp=head;
//		 while(temp!=null) {
//			 length++;
//			 temp=temp.next;
//		 }
//		 int count=((length)/2)+1;
//		 Node current=head;
//		 for(int i=1;i<count;i++) {
//			 current=current.next;
//		 }
//		 System.out.println(current.data);
	 
	
	 Node slow = head;
     Node fast = head;

     
     while (fast != null && fast.next != null) {
         slow = slow.next;
         fast = fast.next.next;
     }

     return slow; // Middle node
	 
	 }
//	 }
	 public void printlist() {
		Node current=head;
		while(current!=null) {
			System.out.println(current.data+" ");
			current=current.next;
		}
		System.out.println();
	 }
	 public static void main(String[] args) {
		 Middleofthelinkedlist list=new Middleofthelinkedlist();
		 list.addnodeatend(90);
		 list.addnodeatend(67);
		 list.addnodeatend(89);
		 list.addnodeatend(12);
		 list.addnodeatend(34);
         //list.addnodeatend(68);
		 //list.printlist();
		 //list.addnodeatend(89);
		 System.out.println("The list after insertion:");
		 list.printlist();
//		 System.out.println("The list after deletion from end is:");
//		 list.deletionfromend();
		 //list.deletionfromend();
		 //list.printlist();
		// list.printlist();
		 Node middle = list.middlefind(list.head);
	     System.out.println("The middle node of the list: " + middle.data);
	
		 
		 
	 }

}
