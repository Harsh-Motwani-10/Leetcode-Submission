class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int vote1 =0;
        int vote2=0;
        int ele1 =0;
        int ele2 = 0;
        for(int i=0;i<nums.length; i++){
            if(vote1==0){
                ele1 = nums[i];
                vote1++;
            }
            else if(ele1==nums[i]) vote1++;

            else if(vote2==0){
                ele2 = nums[i];
                vote2++;
            }
            else if(ele2==nums[i]) vote2++;
            else{
                vote1--;
                vote2--;
            }
        }
        // Count actual frequency
        vote1 = 0;
        vote2 = 0;

        for (int num : nums) {
            if (num == ele1) vote1++;
            else if (num == ele2) vote2++;
        }

        if (vote1 > nums.length / 3) ans.add(ele1);
        if (vote2 > nums.length / 3) ans.add(ele2);

        return ans;
    }
}