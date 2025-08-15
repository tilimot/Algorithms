public class Queue <Item>{
    private Node first;
    private Node last;
    private int size;

    private class Node{
        Item item;
        Node next;
    }

    public int size(){ return this.size;}

    public boolean isEmpty(){ return this.first == null;}

    public void enqueue(Item item){
        Node node = new Node();
        node.item = item;
        if (this.first == null){
            this.first = node;
            this.last = node;
        }
        else {
            this.last.next = node;
            this.last = node;
        }
        this.size++;
    }

    public Item dequeue(){
        Item toReturn = this.first.item;
        this.first = this.first.next;
        this.size--;
        return toReturn;
    }
}
