/**
 * Implements a generic stack.  
 * 
 * @author (Chris Umano)
 * @version (11/17/2026)
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    public void push(E element){
        Node<E> newNode = new Node(element, head);
        head = newNode;
    }

    public E pop(){
        E retVal = head.value;
        head = head.next;

        return retVal;
    }

    public E peek(){
        E retVal;

        if(head != null){
            retVal = head.value;
        }
        else {
            retVal = null;
        }

        return retVal;
    }

    public boolean isEmpty(){
        boolean isEmpty = false;
        if(head == null){
            isEmpty = true;
        }
        return isEmpty;
    }

    public void clear(){
        head = null;
    }

    public int search(Object obj){
        int retVal = 0;
        boolean isFound = false;
        Node finger = head;
        while(finger != null && !isFound){
            if(finger.value.equals(obj)){
                isFound = true;
            }
            retVal++;
            finger = finger.next;
        }

        return retVal;
    }

    public String toString(){
        StringBuffer s = new StringBuffer();

        Node<E> finger = head;

        if(finger == null){
            s.append("");
        }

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
