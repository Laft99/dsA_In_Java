 public class DoublyLinkedList<E>
    {
        //focus on nodes here and DoublyLinkedList class, we can focus on the whole structure
        private static class Node<E>
        {
            private E element;
            private Node<E> prev;
            private Node<E> next;

            public Node(E e, Node<E> p, Node<E> n)
            {
                element = e;
                prev = p;
                next = n;
            }
            public E getElement () { return element;}
            public Node<E> getPrev() {return prev;}
            public Node<E> getNext() {return next;}

            public void setPrev(Node<E> p) {prev = p;}
            public void setNext(Node<E> n) {next = n;}
        } // end of the class Node

    private Node<E> header;
    private Node<E> trailer;
    private int size = 0;

    public DoublyLinkedList()
    {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, header, null);
        header.next= trailer;
    }
    public int sie() {return size;}
    public boolean isEmpty(){return size == 0;} 

    //return first element
    public E first()
    {
        if (isEmpty()) return null;
        return header.getNext().getElement();
    }

    //return last element
    public E last()
    {
        if(isEmpty()) return null;
        return trailer.getPrev().getElement();
    }

    //add an element e to the front
    public addFirst(E e)
    {
        addBetween(e, header, header.getNext());
    }

    // add an element e at the end of the DoublyLinkedList
    public addLast(E e)
    {
        addBetween(e, trailer.getPrev() ,trailer);
    }

    public E removeFirst()
    {
        if(isEmpty()) return null;
        return remove(header.getNext());
    }

    
    public E removeLast()
    {
        if(isEmpty()) return null;
        return remove(trailer.getPrev());
    }

    // all additions happens in between of two nodes even the first one
    public void addBetween(E e, Node<E> predecessor, Node<E> successor)
    {
        Node<E> newest = new Node<>(e, predecessor, successor);
        predecessor.setNext(newest);
        successor.setPrev(newest);
        size++;
    }

    public void remove(Node<e> node)
    {
        Node<e> predecessor =  node.getPrev();
        Node<e> successor = node.getNext();
        predecessor.setNext(successor);
        successor.setPrev(predecessor);
        size--;
        return node.getElement();
    }

 }