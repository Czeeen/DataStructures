public class MySinglyLinkedList<E> {
    
    private static class Node<E> {
        E data;
        Node<E> next;
        
        public Node(E data){
            this.data = data;
            this.next = null;
        }
    }
    Node<E> head;
    int size;

    public MySinglyLinkedList(){
        this.head = null;
        this.size = 0;
    }

    public void addFirst(E element){
        Node<E> firstelement = new Node<E>(element);
        firstelement.next = this.head;
        this.head = firstelement;
        this.size += 1;
    }

    public void printList(){
        Node<E> current = this.head;
        while (current != null){
            System.out.print(current.data);
            current = current.next;
        }
    }

    public void add(E element){ 
        Node<E> current = this.head;
        if (this.head == null){
            addFirst(element);
            return;
        }
        Node<E> newElement = new Node<E>(element);
        while (current.next != null) {
            current = current.next;        
        }
        current.next = newElement;
        newElement.next = null;            
        this.size++;
    }

    public E get(int index){
        if (index < 0 || index >= this.size){
            throw new IndexOutOfBoundsException("Неверный индекс");
            
        }
        Node<E> current = this.head;
        for (int i = 0; i < index; i++){
            current = current.next;
        }
        return current.data;
    }

    public void remove(int index){
        if (index < 0 || index >= this.size){
            throw new IndexOutOfBoundsException("Неверный индекс");
        }
        if (index == 0){
            head = head.next;
            this.size--;
            return;
        }
        Node<E> current = this.head;
        for (int i = 0; i < index - 1; i++){
            current = current.next;
        }
        Node<E> prev = current;
        prev.next = prev.next.next;
        this.size--;
    }

    public void addBetween(int index, E element){
        if (index < 0 || index > this.size){
            throw new IndexOutOfBoundsException("Неверный индекс");
        }

        if (index == 0){
            addFirst(element);
            return;
        }
        if (index == this.size) {
            add(element);
            return;
        }

        Node<E> current = this.head;
        for (int i = 0; i < index - 1; i ++){
            current = current.next;
        }
        Node<E> betweenElement = new Node<E>(element);
        betweenElement.next = current.next;
        current.next = betweenElement;
        this.size++;
    } 

    public static void main(String[] args){
        MySinglyLinkedList list = new MySinglyLinkedList<>();
        list.addFirst("Второй ");
        list.addFirst("Первый ");
        list.add("Третий ");
        list.addFirst("Нулевой ");
        list.addBetween(0, "-1 ");
        list.printList();
    }
}
