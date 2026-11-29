# 78. Subsets

### Difficulty: Medium

## Description
Given an integer array nums of unique elements, return all possible subsets (the power set).

The solution set must not contain duplicate subsets. Return the solution in any order.

 
Example 1:


Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]


Example 2:


Input: nums = [0]
Output: [[],[0]]


 
Constraints:


	1 <= nums.length <= 10
	-10 <= nums[i] <= 10
	All the numbers of nums are unique.

## Submission Details
- **Status**: Accepted
- **Runtime**: 1
- **Memory**: 43884000
- **Language**: java

## Code
```java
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
```
