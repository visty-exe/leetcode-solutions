class Solution {
    public int[][] insert(int[][] interval, int[] newInterval) {
        int i = 0;
        List<int[]> ans = new ArrayList<>();
        int n = interval.length;
        while (i < n && interval[i][1]<newInterval[0]) {
            ans.add(interval[i]);
            i++;
        }

        while(i<n && interval[i][0]<=newInterval[1]){
            newInterval[0]= Math.min(interval[i][0] ,newInterval[0]);
            newInterval[1]= Math.max(interval[i][1] ,newInterval[1]);
            i++;
        }
        ans.add(newInterval);

        while(i<n){
            ans.add(interval[i]);
            i++;
        }

        return ans.toArray(new int[ans.size()][]);
    }
}