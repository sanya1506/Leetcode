class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        HashSet <Integer> set = new HashSet<>();
        int n= grid.length;
        int ans[]= new int[2];
        int expsum=0;
        int actualsum =0;
        for(int i =0; i < n; i++){
            for(int j =0; j<n ;j++){
                actualsum += grid[i][j];
                if(set.contains( grid[i][j])){
                    ans[0]= grid[i][j];
                }
                else {
                    set.add(grid[i][j]);
                }
            }
        }
        expsum=((n*n)*(n*n+1))/2;
        ans[1] = expsum-actualsum + ans[0];
        return ans;

    }
}