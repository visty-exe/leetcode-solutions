class Solution {
    List<List<Integer>> ans= new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        back(0,nums,new ArrayList<>());
        return ans;
    }
    private void  back(int i,int[] nums,List<Integer> path){
        if(i==nums.length){
            ans.add(new ArrayList<>(path));
            return;
        }
        path.add(nums[i]);
        back(i+1,nums,path);
        path.remove(path.size()-1);
        back(i+1, nums, path);
    }
}