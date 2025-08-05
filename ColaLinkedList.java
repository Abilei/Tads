public class ColaLinkedList<T> {
    private class Node {
        T data;
        Node next;
        Node (T data){
            this.data=data;
        }
    }
    public Node head;
    public Node current;
    public int size;

    public ColaLinkedList(){
        head=null;
        current=head;
        size=0;
    }
    public boolean isEmpty(){
        return(size==0);
    }

    public void encolar(T elem){
        Node nuevo = new Node (elem);
        if (isEmpty()){
            head=nuevo;
        }
        for (int i = 0; current.next!= null; i++) {
            current=current.next;
        }
        current.next= nuevo;
        size++;
    }

    public void desencolar(){
        if(isEmpty()){
            System.out.println("la cola esta vacia, no se puede");
        }
        head.next=head;
        size--;
    }
    public T primerElem(){
        if(isEmpty()){
            return null;
        }
        return head.data;
    }
}