class Node{
    int data;
    public Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class LL{
    Node head;
    public LL(){
        head=null;
    }
    //Insert at Beginning
    public void insertAtBegin(int data){
        Node newnode=new Node(data);
        newnode.data=data;
        newnode.next=head;
        head=newnode;
    }
    //Insert at End
    public void insertatEnd(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
             }
        Node temp=head;
        while(temp.next!=null){
        temp=temp.next;}
        temp.next=newnode;  
}     
//Insert at anywhere
    public void insertAtPosition(int data, int position) {
    Node newNode = new Node(data);

    // Insert at beginning
    if (position == 1) {
        newNode.next = head;
        head = newNode;
        return;
    }

    Node temp = head;

    // Move to the node before the insertion position
    for (int i = 1; i < position - 1 && temp != null; i++) {
        temp = temp.next;
    }

    // Invalid position
    if (temp == null) {
        throw new IndexOutOfBoundsException("Invalid position");
    }

    newNode.next = temp.next;
    temp.next = newNode;
}
    public void printList(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
 public static void main(String[] args) {
    LL linked_list=new LL();
     linked_list.insertAtBegin(5);
     linked_list.insertAtBegin(6);
     linked_list.insertatEnd(9);
     linked_list.insertatEnd(10);
     linked_list.insertAtPosition(7,3);

     linked_list.printList();
     

 }
}

