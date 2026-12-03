class Solution {
    public int maxProduct(int[] nums) {
        int n= nums.length;
        int curr=1;
        int max= nums[0];

        for(int num: nums){
            curr*=num;
            max= Math.max(max,curr);
            if(curr==0) curr=1;
        }

        curr=1;
        for(int i=n-1;i>=0;i--){
            curr*=nums[i];
            max= Math.max(max,curr);
            if(curr==0) curr=1;
        }
        return max;

    }
}