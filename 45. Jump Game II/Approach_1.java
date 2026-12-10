class Solution {
    public int jump(int[] nums) {
        int steps = 0;
        int end = 0;
        int n = nums.length;
        int far = 0;
        for (int i = 0; i < n - 1; i++) {
            far= Math.max(far,nums[i]+i);

            if(i==end){
                steps++;
                end= far;
            }
        }
        return steps;
    }
}