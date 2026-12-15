class Solution {
    public int matrixSum(int[][] nums) {
       int score = 0;
       int r= nums.length;
       int c = nums[0].length;

       for(int[] rows: nums){
        Arrays.sort(rows);
       }
       for(int j=c-1; j>=0; j--){
        int max=-1;
        for(int i=0; i<r; i++){
            max = Math.max(max, nums[i][j]);
        }
        score+=max;
       }
       return score;
    }
}