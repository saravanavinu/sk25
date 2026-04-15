class Node 
{
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = this;
        this.next = this;
    }
}


class CircularDoublyLinkedList 
{
    Node head;

  
    public void insertAtHead(int data) 
	{
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node tail = head.prev;

        newNode.next = head;
        newNode.prev = tail;

        tail.next = newNode;
        head.prev = newNode;

        head = newNode;
    }

    
    public void insertAtTail(int data)
	{
        Node newNode = new Node(data);

        if (head == null) 
		{
            head = newNode;
            return;
        }

        Node tail = head.prev;

        newNode.next = head;
        newNode.prev = tail;

        tail.next = newNode;
        head.prev = newNode;
    }

  
    public void insertAtPosition(int data, int position)
	{
        if (position == 1)
			{
            insertAtHead(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;
        int count = 1;

        
        while (count < position - 1 && temp.next != head) 
		{
            temp = temp.next;
            count++;
        }

        
        if (temp.next == head) 
		{
            insertAtTail(data);
            return;
        }

        Node nextNode = temp.next;

        newNode.next = nextNode;
        newNode.prev = temp;

        temp.next = newNode;
        nextNode.prev = newNode;
    }

    
    public void display() 
	{
        if (head == null) 
		{
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(HEAD)");
    }
}


public class Main 
{
    public static void main(String[] args)
	{
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList();

        
        cdll.insertAtHead(20);
        cdll.insertAtHead(10);
        cdll.insertAtTail(40);
        cdll.insertAtPosition(30, 3);

        
        cdll.display();
    }
}