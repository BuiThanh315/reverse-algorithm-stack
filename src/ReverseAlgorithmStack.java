import java.util.EmptyStackException;
import java.util.LinkedList;

public class ReverseAlgorithmStack<T>{
    private LinkedList<T> stack;

    public ReverseAlgorithmStack(){stack =new LinkedList<>();}

    public void push(T element){stack.addFirst(element);}

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack.removeFirst();
    }

    public boolean isEmpty(){
        if (stack.isEmpty()){
            return true;
        }
        return false;
    }

    public int size(){return stack.size();}

    public static <E> void reverse(E[] array) {
        ReverseAlgorithmStack<E> tempStack = new ReverseAlgorithmStack<>();

        for (E element : array) {
            tempStack.push(element);
        }

        for (int i = 0; i < array.length; i++) {
            array[i] = tempStack.pop();
        }
    }
}
