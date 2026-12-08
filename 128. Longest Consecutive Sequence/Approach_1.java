class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for (int n : nums) {
            hs.add(n);
        }
        int ans = 0;
        for (int n : hs) {
            if (!hs.contains(n - 1)) {
                int current = n;
                int count = 1;

                while (hs.contains(current + 1)) {
                    current++;
                    count++;
                }
                ans = Math.max(ans, count);
            }
        }
        return ans;
    }
}