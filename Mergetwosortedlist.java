package Singlylinkedlistpracticequestions;


public class Mergetwosortedlist {
	static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }
	public static Node merge(Node l1,Node l2) {
		Node dummy=new Node(0);
		Node tail=dummy;
		while(l1!=null && l2!=null) {
			if(l1.data<=l2.data) {
				tail.next=l1;
				l1=l1.next;
				
			}
			else {
				tail.next=l2;
				l2=l2.next;
			}
			tail=tail.next;
		}
		// Remaining nodes are merge
		if(l1!=null) {
			tail.next=l1;
		}
		if(l2!=null) {
			tail.next=l2;
		}
		return dummy.next;
		
	}
	public static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " → ");
            head = head.next;
        }
        System.out.println("null");
    }
	public static void main(String[] args) {
		Mergetwosortedlist ss=new Mergetwosortedlist();
        // Shared intersection part
        Node headA = new Node(1);
        headA.next = new Node(2);
        headA.next.next = new Node(5);
       
        Node headB = new Node(4);
        headB.next = new Node(8);

        System.out.println("List A:");
        printList(headA);
        System.out.println("List B:");
        printList(headB);
        System.out.println("After merging the list are:");
        Node result=ss.merge(headA, headB);
        ss.printList(result);
        
        
        
        
        
        }



}
