class Node{
    int data;
    Node next;
    Node(int value){
        this.data=value;
        this.next=null;
    }

}
class UserList {
    Node head;
    public void insertAtBegin(int value){
        Node newnode=new Node(value);
        newnode.next=head;
        head=newnode;
        System.out.println("Inserted at head");
    }
    public void insertAtEnd(int value){
        Node newnode = new Node(value);
        if(head==null){
            head=newnode;
            System.out.println("Inserted at end");
            return;
        }
        else{
            Node temp=head;
            while (temp.next!=null) {
                temp=temp.next;
                
            }
            temp.next=newnode;
            System.out.println("Inserted at end");
        }
    }
    public void deleteAtBegin(){
         if(head==null){
            System.out.println("empty");
        }
        head=head.next;
        System.out.println("Delete at begin");
    }
    public void deleteAtEnd(){
        if(head==null){
            System.out.println("Empty");
        }
        else if(head.next==null){
            head=null;
            System.out.println("Delete at end");
        }
        else{
            Node temp = head;
            while (temp.next.next!=null) {
                temp=temp.next;
                
            }
            temp.next=null;
            System.out.println("Delete at end");
        }
    }
    public void display(){
        if(head==null){
            System.out.println(0);
        }
        Node temp=head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public void insertAtPosition(int value,int pos){
        Node newnode = new Node(value);
        if(pos==0){
            newnode.next=head;
            head=newnode;
            System.out.println("Inserted at"+pos);
        }
        else{
            Node temp=head;
            for(int i=0;i<pos;i++){
                if(temp==null){
                    System.out.println("out of bounce");
                    return;
                }
                temp=temp.next;
            }
            System.out.println("Inserted at "+pos);
            newnode.next=temp.next;
            temp.next=newnode;

        }

    }
    public void deleteAtPosition(int pos){
        if(head==null){
            System.out.println("Empty");
            return;
        }
         else if(pos==0){
            head=head.next;
            System.out.println("Delete at "+pos);
            return;
        }
        else{
            Node temp=head;
            for(int i=0;i<pos-1;i++){
                if(temp==null){
                    System.out.println("out of bounce");
                    return;
                }
                temp=temp.next;
            }
            if(temp.next==null){
                System.out.println("out of bounce");
                return;
            }
            temp.next=temp.next.next;

        }
    }
    public int size(){
        int count=0;
        Node temp = head;
        while (temp!=null) {
            count++;
            temp=temp.next;
            
        }
        return count;
    }
}
public class Linked {
        public static void main(String[] args) {
        UserList u1 = new UserList();
        u1.insertAtBegin(10);
        u1.insertAtEnd(20);
        u1.insertAtBegin(5);
        u1.deleteAtBegin();
        u1.display();
        System.out.println(u1.size());
        
    }
}
