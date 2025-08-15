import java.util.Iterator;
import java.util.ListIterator;

public class Bag <Item> implements Iterable<Item> {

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

    public Iterator<Item> iterator() {
        return new ListIterator<Item>() {
            @Override
            public boolean hasNext() {
                return false;
            }

            @Override
            public Item next() {
                return null;
            }

            @Override
            public boolean hasPrevious() {
                return false;
            }

            @Override
            public Item previous() {
                return null;
            }

            @Override
            public int nextIndex() {
                return 0;
            }

            @Override
            public int previousIndex() {
                return 0;
            }

            @Override
            public void remove() {

            }

            @Override
            public void set(Item item) {

            }

            @Override
            public void add(Item item) {

            }
        }
    }

}
