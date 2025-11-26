// In the form of LinkedList =>

// public class StackClass {
//     static class Node {
//         int data;
//         Node next;

//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     static class Stack {
//         public static Node head;
//         public static boolean isEmpty() {
//             return head == null;
//         }

//         public static void push(int data) {
//             Node newNode = new Node(data);
//             if(isEmpty()) {
//                 head = newNode;
//                 return;
//             }

//             newNode.next = head;
//             head = newNode;
//         }

//         public static int pop() {
//             if(isEmpty()) {
//                 return -1;
//             }

//             int top = head.data;
//             head = head.next;
//             return top;
//         }

//         public static int peek() {
//             if(isEmpty()) {
//                 return -1;
//             }

//             int top = head.data;
//             return top;
//         }

//     }

//     public static void main(String[] args) {
//         Stack list = new Stack();
//         list.push(5);
//         list.push(6);
//         list.push(9);
//         list.push(10);

//         while(!list.isEmpty()) {
//             System.out.println(list.peek());
//             list.pop();
//         }
//     }
// }

// In the form of ArrayList =>

// import java.util.ArrayList;

// public class StackClass {
//     static class Stack {
//         static ArrayList<Integer> list = new ArrayList<>();
//         public static boolean isEmpty() {
//             return list.size() == 0;
//         }

//         // push
//         public static void push(int data) {
//             list.add(data);
//         }

//         // pop
//         public static int pop() {
//             if(isEmpty() == true) {
//                 return -1;
//             }

//             int top = list.get(list.size()-1);
//             list.remove(list.size()-1);
//             return top; 
//         }

//         // peek
//         public static int peek() {
//             if(isEmpty() == true) {
//                 return -1;
//             }

//             return list.get(list.size()-1);
//         }
//     }

//     public static void main(String[] args) {
//         Stack list = new Stack();
//         list.push(5);
//         list.push(6);
//         list.push(9);
//         list.push(10);

//         while(!list.isEmpty()) {
//             System.out.println(list.peek());
//             list.pop();
//         }
//     }
// }

// By collection framework

// import java.util.*;

// public class StackClass {
//     public static void main(String[] args) {
//         Stack<Integer> list = new Stack<>();
//         list.push(5);
//         list.push(6);
//         list.push(9);
//         list.push(10);

//         while(!list.isEmpty()) {
//             System.out.println(list.peek());
//             list.pop();
//         }
//     }
// }

// Ques :- Push at the bottom of Stack

// import java.util.*;

// public class StackClass {

//     public static void pushAtBottom(int data, Stack<Integer> s) {
//         if(s.isEmpty()) {
//             s.push(data);
//             return;
//         }

//         int top = s.pop();
//         pushAtBottom(data, s);
//         s.push(top);
//     }
//     public static void main(String[] args) {
//         Stack<Integer> list = new Stack<>();
//         list.push(1);
//         list.push(2);
//         list.push(3);

//         pushAtBottom(4, list);
        

//         while(!list.isEmpty()) {
//             System.out.println(list.peek());
//             list.pop();
//         }
//     }
// }

// Ques. Reverse a Stack =>

import java.util.*;

public class StackClass {

    public static void pushAtBottom(int data, Stack<Integer> s) {
        if(s.isEmpty()) {
            s.push(data);
            return;
        }

        int top = s.pop();
        pushAtBottom(data, s);
        s.push(top);
    }

    public static void reverseStack(Stack<Integer> s) {
        if(s.isEmpty()) {
            return;
        }

        int top = s.pop();
        reverseStack(s);
        pushAtBottom(top, s);
    }
    public static void main(String[] args) {
        Stack<Integer> list = new Stack<>();
        list.push(1);
        list.push(2);
        list.push(3);

        reverseStack(list);
        
        while(!list.isEmpty()) {
            System.out.println(list.peek());
            list.pop();
        }
    }
}