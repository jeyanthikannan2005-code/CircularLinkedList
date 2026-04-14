
package javaapplication44;
public class CircluarDoubly {
    Node1 head;
    
    // Insert at HEAD
    void insertHead(int data)
    {
        Node1 n1 = new Node1(data);
        
        if(head == null)
        {
            head = n1;
            head.next = head;
            head.prev = head;
        }
        else
        {
            Node1 last = head.prev;
            
            n1.next = head;
            n1.prev = last;
            
            last.next = n1;
            head.prev = n1;
            
            head = n1;
        }
    }
    
    // Insert at TAIL
    void insertTail(int data)
    {
        Node1 n1 = new Node1(data);
        
        if(head == null)
        {
            head = n1;
            head.next = head;
            head.prev = head;
        }
        else
        {
            Node1 last = head.prev;
            
            last.next = n1;
            n1.prev = last;
            n1.next = head;
            head.prev = n1;
        }
    }
    
    // Insert at POSITION
    void insertAtPosition(int data, int pos)
    {
        if(pos == 1)
        {
            insertHead(data);
            return;
        }
        
        Node1 n1 = new Node1(data);
        Node1 temp = head;
        
        for(int i = 1; i < pos - 1; i++)
        {
            temp = temp.next;
            
            if(temp == head)
            {
                System.out.println("Invalid Position");
                return;
            }
        }
        
        Node1 nextNode = temp.next;
        
        temp.next = n1;
        n1.prev = temp;
        
        n1.next = nextNode;
        nextNode.prev = n1;
    }
    
    // Display
    void display()
    {
        if(head == null)
        {
            System.out.println("List is empty");
            return;
        }
        
        Node1 temp = head;
        
        do
        {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        while(temp != head);
        
        System.out.print("(HEAD)");
    }
}
