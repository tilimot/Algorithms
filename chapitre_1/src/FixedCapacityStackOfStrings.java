public class FixedCapacityStackOfStrings {
    private String[] stack;
    private int size;

    public FixedCapacityStackOfStrings(int limit) {
        this.stack = new String[limit];
        this.size = 0;
    }

    public void push(String item){
        if (this.size<this.stack.length) {
            this.stack[this.size] = item;
            this.size += 1;
        }
    }

    public String pop(){
        this.size-=1;
        return this.stack[this.size];
    }

    public boolean isEmpty(){
        return this.size == 0;
    }

    public int size(){
        return this.size;
    }

}
