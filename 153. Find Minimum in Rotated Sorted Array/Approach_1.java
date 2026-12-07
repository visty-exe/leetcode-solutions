class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int end = nums.length - 1;

        while (left < end) {
            int mid = left + (end - left) / 2;

            if (nums[mid] > nums[end]) {
                left = mid + 1;
            } else{
                end = mid;
            }
        }
        return nums[left];
    }
}