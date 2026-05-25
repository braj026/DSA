package linkelist;

public class linklistConstructor {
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
    public linklistConstructor(int value){
        Node newNode=new Node(value);
        head=newNode;
        tail=newNode;
        lenght=1;
    }

    public void printList(){
        Node temp=head;
        while (temp != null){
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void getHead(){
        System.out.println("Head :"+head.value);
    }

    public void getTail(){
        System.out.println("Tail :"+tail.value);
    }

    public void getLenght(){
        System.out.println("Lenght :"+lenght);
    }
}
class Main{
    public static void main(String[] args){
        linklistConstructor mylink= new linklistConstructor(4);
        mylink.printList();
        mylink.getHead();
        mylink.getTail();
        mylink.getLenght();
    }
}
