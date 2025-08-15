package Singlylinkedlistpracticequestions;


public class palindromelinkedlist {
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
	 public boolean ispalindrome(Node head) {
		 if(head==null || head.next==null) {
			 return true;
		 }
		 Node slow=head;
		 Node fast=head;
		 while(fast!=null && fast.next!=null) {
			 slow=slow.next;
			 fast=fast.next.next;
		 }
		 Node secondhalf=reverse(slow);
		 Node firsthalf=head;
		 while(secondhalf!=null) {
			 if(firsthalf.data!=secondhalf.data) {
				 return false;
			 }
			 firsthalf=firsthalf.next;
			 secondhalf=secondhalf.next;
		 }
		 return true;
	 }
	 private Node reverse(Node head) {
		 Node prev=null;
		 while(head!=null) {
			 Node temp=head.next;
			 head.next=prev;
			 prev=head;
			 head=temp;
		 }
		 return prev;
	 }
	 public void printlist() {
		Node current=head;
		while(current!=null) {
			System.out.println(current.data+" ");
			current=current.next;
		}
		System.out.println();
	 }
	 public static void main(String[] args) {
		 palindromelinkedlist list=new palindromelinkedlist();
		 list.addnodeatend(1);
		 list.addnodeatend(2);
		 list.addnodeatend(1);
		 list.addnodeatend(2);
		 list.addnodeatend(1);
		 //list.printlist();
		 //list.addnodeatend(89);
		 System.out.println("The list after insertion:");
		 list.printlist();
//		 System.out.println("The list after deletion from end is:");
//		 list.deletionfromend();
		 //list.deletionfromend();
		 //list.printlist();
//		 System.out.println("The list after nth  deletion from end is:");
//		 list.removenthfromend(3);
		// list.printlist();
		if(list.ispalindrome(list.head)) {
			System.out.println("the list is palindrome:");
		}
		else {
			System.out.println("The list is not palindrome");
		}
		 
	 }
	

}
