package Singlylinkedlistpracticequestions;
public class DetectCyclelinekdlist {
    private Node head;
    private Node tail;

    private class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }
    public void AddAtBegining(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
    }

    public void print() {
        if (head == null) {
            System.out.println("List is empty.");
        } else {
            System.out.println("The Nodes of List are:");
            Node currentNode = head;
            while (currentNode != null) {
                System.out.print(currentNode.data + " ");
                currentNode = currentNode.next;
            }
            System.out.println();
        }
    }
    public boolean Detectcycle() {
    	Node slow=head;
    	Node fast=head;
    	while(fast!=null && fast.next!=null) {
    		slow=slow.next;
    		fast=fast.next.next;
    		if(slow==fast) {
    			return true;
    		}
    	}
    	return false;
    }
    public static void main(String[]  args) {
    	DetectCyclelinekdlist list=new DetectCyclelinekdlist();
    	list.AddAtBegining(10);
    	list.AddAtBegining(20);
    	list.AddAtBegining(50);
    	list.AddAtBegining(30);
    	list.AddAtBegining(60);
    	list.AddAtBegining(80);
    	list.print();
    	System.out.println(list.Detectcycle());
    	
    	
    	
    }
}