package linkelist;

public class LinklistRemoveLast {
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

    LinklistRemoveLast(int value){
        Node newNode =new Node(value);
        head=newNode;
        tail=newNode;
        lenght=1;
    }

    public Node removeLastLink(){
        if(lenght==0) return null;
        Node temp=head;
        Node pre=head;

        while (temp.next != null){
            pre=temp;
            temp=temp.next;
        }
        tail=pre;
        tail.next=null;
        lenght--;

        if(lenght==0){
            head=null;
            tail=null;
        }
        return temp;
    }

    public void appendlist(int value){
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
}
class MainRemove{
    public static void main(String[] args){
        LinklistRemoveLast myLink=new LinklistRemoveLast(1);
        myLink.appendlist(2);
        myLink.appendlist(3);
        myLink.printList();
        System.out.println("Removed Node :"+myLink.removeLastLink().value);
        System.out.println("Removed Node :"+myLink.removeLastLink().value);
        System.out.println("Removed Node :"+myLink.removeLastLink().value);
        System.out.println("Removed Node :"+myLink.removeLastLink());

    }
}