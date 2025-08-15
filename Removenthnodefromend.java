package Singlylinkedlistpracticequestions;


public class Removenthnodefromend {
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
	 public void removenthfromend(int n) {
		 int length=0;
		 Node temp=head;
		 while(temp!=null) {
			 length++;
			 temp=temp.next;
		 }
		 if (n==length) {
			 head=head.next;
		 }
		 Node previous=null;
		 Node current=head;
		 for(int i=1;i<length-n+1;i++) {
			 previous=current;
			 current=current.next;
		 }
		 if(previous.next!=null && current!=null) {
			 previous.next=current.next;
			 if(previous.next==null) {
				 tail=previous;
			 }
		 }
		 
		 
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
		 Removenthnodefromend list=new Removenthnodefromend();
		 list.addnodeatend(90);
		 list.addnodeatend(67);
		 list.addnodeatend(89);
		 list.addnodeatend(12);
		 list.addnodeatend(34);
		 //list.printlist();
		 //list.addnodeatend(89);
		 System.out.println("The list after insertion:");
		 list.printlist();
//		 System.out.println("The list after deletion from end is:");
//		 list.deletionfromend();
		 //list.deletionfromend();
		 //list.printlist();
		 System.out.println("The list after nth  deletion from end is:");
		 list.removenthfromend(3);
		 list.printlist();
		 
	 }
	

}
