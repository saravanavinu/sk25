
class Node
 {
    int data;
    Node prev;
    Node next;

    Node(int data)
	{
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}


class DoublyLinkedList
 {
    Node head;

    
    public void insertAtEnd(int data) 
	{
        Node newNode = new Node(data);

        if (head == null)
			{
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null)
			{
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }

    
    public void insertAtPosition(int data, int position)
	{
        Node newNode = new Node(data);

      
        if (position == 1)
			{
            newNode.next = head;
            if (head != null)
				{
                head.prev = newNode;
            }
            head = newNode;
            return;
        }

        Node temp = head;
        int count = 1;

        
        while (temp != null && count < position - 1) 
		{
            temp = temp.next;
            count++;
        }

        if (temp == null)
			{
            System.out.println("Position out of bounds");
            return;
        }

       
        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null)
			{
            temp.next.prev = newNode;
        }

        temp.next = newNode;
    }

   
    public void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
}


public class Main1
{
    public static void main(String[] args) 
	{
        DoublyLinkedList dll = new DoublyLinkedList();

       
        dll.insertAtEnd(10);
        dll.insertAtEnd(20);
        dll.insertAtEnd(40);
        dll.insertAtEnd(50);

        
        dll.insertAtPosition(30, 3);

        
        dll.display();
    }
}