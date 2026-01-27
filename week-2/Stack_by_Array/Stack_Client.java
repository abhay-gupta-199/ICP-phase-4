
class Stack_Client {

    public static void main(String[] args) {
        Stack st = new Stack(5);

        System.out.println(st.isEmpty());
        st.push(4);
        st.push(54);
        st.push(97);
        st.push(2);
        st.push(26);
        st.push(7);
        System.out.println(st.pop());
        System.out.println(st.pop());
        st.push(9);
        System.out.println(st.peek());
        System.out.println(st.isEmpty());
        System.out.println(st.size());
    }
}
