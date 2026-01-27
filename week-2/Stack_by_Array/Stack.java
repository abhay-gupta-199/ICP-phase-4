
class Stack {

    int ar[], idx = -1, size;

    Stack(int n) {
        size = n;
        ar = new int[n];
    }

    void push(int val) {
        if (idx + 1 >= size) {
            System.out.println("StackOverflowException");
            return;
        }
        ar[++idx] = val;
    }

    int pop() {
        if (idx == -1) {
            System.out.print("StackUnderflowException");
            return -1;
        }
        return ar[idx--];
    }

    int peek() {
        if (idx == -1) {
            System.out.print("StackUnderflowException");
            return -1;
        }
        return ar[idx];
    }

    boolean isEmpty() {
        return idx == -1;
    }

    int size() {
        return idx + 1;
    }
}
