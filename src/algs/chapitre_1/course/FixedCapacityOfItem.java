public class FixedCapacityOfItem <Item>{
    private Item[] stack;
    private int size; // == 0

    public FixedCapacityOfItem(int limit){
        this.stack = (Item[]) new Object[limit];
    }

    public void push(Item item){
        this.stack[this.size++] = item;
    }

    public Item pop(){
        return this.stack[this.size--];
    }

    public boolean isEmpty(){return this.size == 0;}

    public int size() {return this.size;}


}
