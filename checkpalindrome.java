class checkpalinrome {
    static boolean isPalindrome(String str) {
        Stack s = new Stack();

        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != (char)s.pop()) {
                return false;
            }
        }

        return true;
    }
}
