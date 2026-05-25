package linkelist;

public class LinkedlistPrepend {
    private Node head;
    private Node tail;
    private int lenght;

    class Node{
        int value;
        Node next;

        Node(int value){
            this.value=value;
        }
    }

    LinkedlistPrepend(int value){
        Node newNode= new Node(value);
        head=newNode;
        tail=newNode;
        lenght=1;
    }

    public void prepend(int value){
        Node newNode=new Node(value);

        if(lenght==0){
            head=newNode;
            tail=newNode;
        }else{
            newNode.next=head;
            head=newNode;
        }
        lenght++;
    }

    public void printList(){
        Node temp=head;
        while(temp != null){
            System.out.println(temp.value);
            temp=temp.next;
        }
    }
}

class MainPrepend{
    public static void main(String[] args) {
        LinkedlistPrepend myList=new LinkedlistPrepend(2);
        myList.prepend(3);
        myList.prepend(4);
        myList.printList();
    }
}
