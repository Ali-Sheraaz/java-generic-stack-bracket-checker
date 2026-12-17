
//Part A implement a stack<A> class

import java.util.EmptyStackException;

public class Stack<A>{

    static class Node<A> {
        A data;
        Node<A> next;

        public Node(A data) {
            this.data = data;
            this.next = null;
        }

    }

    // create the head and stacksize
    private Node<A> topNode;
    private int stackSize;

    //constructor
    public Stack() {
        topNode = null;
        stackSize = 0;
    }

    public boolean isEmpty() {
        return topNode == null; // if head is null then there is nothing in the stack
    }

    public void push(A data) {
        Node<A> newNode = new Node<>(data);
        
        // try newnode = topNode and topNode  = newNode 
        // if that no work try topNode  = newNode then newNode = topNode
        // else newNode.next = topNode, and topNode = newNode
        newNode.next = topNode;
        topNode = newNode;

        stackSize++;
    }

    public void pop() throws EmptyStackException {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        topNode = topNode.next;
        stackSize--;
    }

    public A top() throws EmptyStackException {
        if(isEmpty()) {
            throw new EmptyStackException();
        }
        return topNode.data;
    }

    public int size() {
        return stackSize;

    }

    public static boolean bracketCheck(String input) {
        Stack<Character> brack = new Stack<>();

        //create a for loop til the input length
        for(int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if(ch == '[' || ch == '(' || ch == '{') {
                brack.push(ch);
            }

            else if(ch == ']' || ch == ')' || ch == '}') {
                
                if(brack.isEmpty()) {
                    return false;
                }

                //check with corresnponding since the opening are first use head
                char openBrac = brack.top();

                //compare
                if(ch == ']' && openBrac == '[' || ch == ')' && openBrac == '('
                        || ch == '}' && openBrac == '{') {
                    brack.pop();
                    // pop them if they same

                } // else if we cant find a corresponding then return false since the strack wont be empty
                else {
                    return false;
                }
            }
        }

        return brack.isEmpty(); // return the boolean value of the stack
    }
    public static void main(String[] args) {
    
        String b1 = "{}";
        String b2 = "{";
        String b3 = "}";
        String b4 = "{[()}]";
        String b5 = "{[()]}";
        String b6 = "{[()]} () []";
        System.out.println("input1: " + b1 + ". does it work? " + bracketCheck(b1));
        System.out.println("input2: " + b2 + ". does it work? " + bracketCheck(b2));
        System.out.println("input: " + b3 + ". does it work? " + bracketCheck(b3));
        System.out.println("input4: " + b4 + ". does it work? " + bracketCheck(b4));
        System.out.println("input5: " + b5 + ". does it work? " + bracketCheck(b5));
        System.out.println("input6: " + b6 + ". does it work? " + bracketCheck(b6));

    }
}
