import java.util.Iterator;

public class CircularLinkedList<Item> implements Iterable<Item>{

    private int size;
    private Node first;
    private Node last;

    private class Node<Item> {
        Item item;
        Node next;
    }

    public CircularLinkedList() {
        Node node = new Node();
        this.first = node;
        this.last = node;
    }

    public boolean isEmpty(){ return this.size>0;}

    public int size(){return this.size;}

    public void enqueue(Item item){
        Node node = new Node();
        node.item = item;
        this.last.next = node;
        this.last=node;
        node.next = this.first;
        this.size++;
    }

    public Item remove(int index){
        if (index>size || index<=0){
            throw new IndexOutOfBoundsException();
        }
        else {
            int i= 0;
            Node current=this.first;
            Node previous=this.last.next;
            while(i<index){
                previous = current;
                current = current.next;
            }
            Item item = (Item) current.item;
            previous.next=current.next;
            return item;
        }
    }

    public Iterator<Item> iterator(){
        return new ListIterator(first);
    }

    private class ListIterator implements Iterator<Item>{
        Node current;
        int i;

        private ListIterator(Node first){
            this.current = first;
        }

        @Override
        public boolean hasNext() {
            return size>0;
        }

        @Override
        public Item next(){

            this.i++;
            current = current.next;
            return (Item) current.item;
        }

    }
}