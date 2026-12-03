class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int curr=0;
        int max= nums[0];

        for(int m: nums){
            curr +=m;
            if(curr>max) max=curr;
            if(curr<0) curr=0;
        }
        return max;
    }
}