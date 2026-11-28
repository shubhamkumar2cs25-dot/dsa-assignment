class reverse {

    // 1. Reverse a String
    static String reverseString(String str) {
        Stack s = new Stack();

        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        String reversed = "";

        while (!s.isEmpty()) {
            reversed = reversed + (char)s.pop();
        }

        return reversed;
    }
}
