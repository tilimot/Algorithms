import java.util.Iterator;
import java.util.ListIterator;

public class Bag <Item> {

    int size;
    Node first;

    private class Node{
        Item item;
        Node next;
    }

    public void add(Item item){
        Node node = new Node();
        node.item = item;
        node.next = this.first;
        this.first = node;
        this.size++;
    }

    public boolean isEmpty(){ return this.first==null;}

    public int size(){return this.size; }

}
