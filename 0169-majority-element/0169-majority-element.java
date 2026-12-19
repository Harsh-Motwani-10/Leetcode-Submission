class Solution {
    public int majorityElement(int[] nums) {
        int vote =0;
        int candidate = 0;

        for(int i=0;i<nums.length; i++){
            if(vote==0){
                candidate = nums[i];
                vote++;
            }
            else if(candidate==nums[i]) vote++;
            else vote--;
        }
        return candidate;
    }
}