class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int curr : asteroids) {
            boolean destroyed = false;
            while (!st.isEmpty() && st.peek() > 0 && curr < 0) {
                if (st.peek() < Math.abs(curr)) {
                    st.pop();
                } else if (st.peek() == Math.abs(curr)) {
                    st.pop();
                    destroyed = true;
                    break;
                } else {
                    destroyed = true;
                    break;
                }
            }

            if (!destroyed) {
                st.push(curr);
            }
        }

        int[] ans = new int[st.size()];
        for (int i = ans.length - 1; i >= 0; i--) {
            ans[i] = st.pop();
        }
        return ans;
    }
}