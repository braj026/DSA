package linkelist;

public class LinklistAppend {
    private Node head;
    private Node tail;
    private int lenght;

    public LinklistAppend(int value) {
        Node newNode=new Node(value);
        head=newNode;
        tail=newNode;
        lenght=1;
    }

    class Node {
        int value;
        Node next;

        Node(int value){
            this.value=value;
        }
    }
    public void appped(int value){
        Node newNode=new Node(value);

        if(lenght==0){
            head=newNode;
            tail=newNode;
        }else{
            tail.next=newNode;
            tail=newNode;
        }
        lenght++;
    }

    public void printList(){
        Node temp=head;
        while (temp != null){
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void getLenght(){
        System.out.println("lenght :"+lenght);
    }
}
class MainAppend{
    public static void main(String[] args){
        LinklistAppend myLinklist =new LinklistAppend(1);
        myLinklist.appped(2);
        myLinklist.appped(3);
        myLinklist.appped(4);
        myLinklist.appped(5);

        myLinklist.getLenght();
        myLinklist.printList();
    }
}
