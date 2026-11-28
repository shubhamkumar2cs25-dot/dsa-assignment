public class reverseStack {
    static Stack reverseStack(Stack original) {
        Stack reversed = new Stack();

        while (!original.isEmpty()) {
            reversed.push(original.pop());
        }

        return reversed;
    }

}
