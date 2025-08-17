public class LinkedList<Item>{
    Node<Item> top;
    int size;

    public LinkedList(){
        this.top = new Node<Item>(null);
        this.size = 0;
    }

    public void push(Item data){
        Node<Item> node = new Node<Item>(data);
        node.setPrevious(top);
        this.top = node;
        this.size +=1;
    }

    public Item pop(){
        Item toPop = this.top.getData();
        this.top = this.top.getPrevious();
        return toPop;
    }



    public static class Node<Item>{
        Item data;
        Node<Item> previous;

        public Node(Item data){
            this.data = data;
            this.previous = null;

        }

        public void setPrevious(Node<Item> previous) {
            this.previous = previous;
        }

        public void setData(Item data) {
            this.data = data;
        }

        public Node<Item> getPrevious() {
            return previous;
        }

        public Item getData() {
            return data;
        }
    }

}
