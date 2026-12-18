class Solution {

    private int eval(int a, int b, String token) {
        if (token.equals("+"))
            return a + b;
        if (token.equals("-"))
            return a - b;
        if (token.equals("*"))
            return a * b;

        return a / b;
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for (String token : tokens) {
            if (!token.equals("+") &&
                    !token.equals("-") &&
                    !token.equals("*") &&
                    !token.equals("/")) {

                st.push(Integer.parseInt(token));
            } else {
                int b = st.pop();
                int a = st.pop();

                int res = eval(a, b, token);
                st.push(res);
            }
        }
        return st.peek();
    }
}