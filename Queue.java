/**
 * Implements a generic queue.
 * 
 * @author (names)
 * @version (date)
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }
    
    public void enqueue(E element){
        Node newNode = new Node(element, null);
        
        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }
    }
    
    public E getFront(){
        E retVal;
        if(head == null){
            retVal = null;
        }
        else {
            retVal = head.value;
        }
        return retVal;
    }
    
    public boolean isEmpty(){
        boolean isEmpty;
        if(head == null){
            isEmpty = true;
        }
        else {
            isEmpty = false;
        }
        return isEmpty;
    }
    
    public void clear(){
        head = null;
    }
    
    public E dequeue(){
        E retVal = head.value;
        head = head.next;
        
        return retVal;
    }
    
    public String toString(){
        StringBuffer s = new StringBuffer();
        Node<E> finger = head;
        
        while(finger != null){
            if(finger == head){
                s.append("" + finger.value);
            }
            else{    
                s.append(" " + finger.value);
            }
            finger = finger.next;
        }
        
        return s.toString();
    }
}
