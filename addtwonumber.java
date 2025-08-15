package Singlylinkedlistpracticequestions;


public class addtwonumber {
	static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }
	public Node addstwonumber(Node A,Node B) {
		Node dummy=new Node(0);
		Node current=dummy;
		int carry=0;
		while(A!=null || B!=null || carry>0 ) {
			int sum=carry;
			if (A != null) {
                sum += A.data;  // Add l1's digit
                A = A.next;   // Move to next
            }

            if (B != null) {
                sum += B.data;  // Add l2's digit
                B = B.next;   // Move to next
            }

            carry = sum / 10; // Calculate new carry
            current.next = new Node(sum % 10); // Add digit to result
            current = current.next; // Move forward
        }
		return dummy.next;

			
		}
	

   

    // Helper to print a list
    public static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " → ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
    	addtwonumber ss=new addtwonumber();
        // Shared intersection part
        // List A: 10 → 20 → 30 → 40 → 50
        Node headA = new Node(1);
        headA.next = new Node(8);
        headA.next.next = new Node(2);
        // List B: 15 → 25 → 40 → 50
        Node headB = new Node(6);
        headB.next = new Node(2);

        System.out.println("List A:");
        printList(headA);
        System.out.println("List B:");
        printList(headB);
       Node result= ss.addstwonumber(headA, headB);
       System.out.println("result:");
       printList(result);
    }

}
