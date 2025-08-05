public class PilaLinkedList <T> {
    private class Node {
        T data;
        Node next;
        Node(T data){
            this.data = data;
        }
    }
    public Node head;
    public int size;
    public Node current;

    public PilaLinkedList (){
        head = null;
        size = 0;
        current = head;
    }
    public boolean isEmpty(){
        return (size == 0 );
    }

    public void apilar ( T elem){
        Node nuevo = new Node(elem);
        nuevo.next = head;
        head = nuevo;
        size ++;
    }

    public void desapilar (){
        if (isEmpty()){
            System.out.println("no hay elemento para desapilar");
        }
        else{
            head = head.next;
            size--;
        }
    }

    public T tope(){
        if (isEmpty()){
            return null;
        } else{
            return head.data;
        }
    }

    public int tamaño (){
        return size;
    }
}