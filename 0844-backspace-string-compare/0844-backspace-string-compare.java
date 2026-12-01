
class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> s1 = build(s);
        Stack<Character> s2 = build(t);
        return s1.equals(s2);

    }

    private Stack<Character> build(String p) {
        Stack<Character> st = new Stack<>();
        for (char ch : p.toCharArray()) {
            if (ch == '#') {
                if (!st.isEmpty()) {
                    st.pop();//backspace
                }

            } else {
                st.push(ch);
            }
        }
        return st;
    }

}