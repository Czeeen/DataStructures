import java.util.NoSuchElementException;

public class MyDoublyLinkedList<E> {
    private static class Node<E> {
        E vall;
        Node<E> next;
        Node<E> prev;
        
        public Node(E val){
            this.vall = val;
            this.next = null;
            this.prev = null;
        }
    }
    Node<E> head;
    Node<E> tail;
    int size;
    public void firstElement(Node<E> element){
        head = element;
        tail = element;
        size++;
    }

    public void addFirst(E element){
        Node<E> headElement = new Node<E>(element);
        if(head == null && tail == null){
            firstElement(headElement);
            return;
        }
        headElement.next = this.head;
        headElement.prev = null;
        this.head.prev = headElement;  
        this.head = headElement;
        size++;
    }

    public void addLast(E element){
        Node<E> tailElement = new Node<E>(element);
        if(head == null && tail == null){
            firstElement(tailElement);
            return;
        }
        tailElement.next = null;
        tailElement.prev = this.tail;
        this.tail.next = tailElement;
        this.tail = tailElement;
        size++;
    }

    public void addAtIndex(int index, E element){
        if(index < 0 || index > this.size){
            throw new IndexOutOfBoundsException("Неверный индекс");  
        }
        if(index == 0){
            addFirst(element);
            return;
        }
        if (index == this.size) {
            addLast(element);
            return;
        }
        
        Node<E> count = head;
        Node<E> indexEllement = new Node<E>(element);
        for(int i = 0; i < index; i++){
            count = count.next;
        }
        indexEllement.next = count;
        indexEllement.prev = count.prev;
        count.prev.next = indexEllement;
        count.prev = indexEllement;
        size++;
    }

    public E removeFirst(){
        if (this.head == null) {
            throw new NoSuchElementException("Список пуст, удалять нечего");
        }
        E removedValue = head.vall;
        if (size == 1){
            this.head = null;
            this.tail = null; 
        }else{
            head.next.prev = null;
            head = head.next;
        }
        size--;
        return removedValue;
        }

    public E removeLast(){
        if (this.tail == null) {
            throw new NoSuchElementException("Список пуст, удалять нечего");
        }
        E removedValue = tail.vall;
        if (size == 1) {
            this.head = null;
            this.tail = null; 
        }else{
            tail.prev.next = null;
            tail = tail.prev;
        }
        size--;
        return removedValue;
    }
    public E removeAtIndex(int index){
        if (this.tail == null || this.head == null) {
            throw new NoSuchElementException("Список пуст, удалять нечего");
        }
        if (index < 0 || index >= this.size){
            throw new IndexOutOfBoundsException("Неверный индекс");
        }
        if(index == 0){
            return (removeFirst());
        }
        if(index == size -1){
            return (removeLast());
        }
         
        Node<E> count = head;
        for(int i = 0; i < index; i++){
            count = count.next;
        }
        E removedValue = count.vall;
        count.next.prev = count.prev;
        count.prev.next = count.next;
        size--;
        return removedValue;
    }


}