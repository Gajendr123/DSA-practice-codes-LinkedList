package Singlylinkedlistpracticequestions;
class linkedlist1 {
    private Node head = null;
    private Node tail = null;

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
    public void reverse() {
        Node prev = null;
        Node current = head;
        Node next = null;

        tail = head;  

        while (current != null) {
            next = current.next;   // Store next node
            current.next = prev;   // Reverse pointer
            prev = current;        // Move prev forward
            current = next;        // Move current forward
        }

        head = null; 
    }

    public static void main(String[] args) {
        linkedlist1 list = new linkedlist1();
        list.AddAtBegining(89);
        list.AddAtBegining(87);
        list.AddAtBegining(23);
        list.AddAtBegining(12);

        list.print();              
        list.reverse();           
        System.out.println("After Reversing:");
        list.print();              
    }
}
