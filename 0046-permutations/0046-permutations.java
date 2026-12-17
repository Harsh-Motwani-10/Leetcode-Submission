class Solution {
    public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> list = new ArrayList<>();
    backtrack(list, new ArrayList<>(), nums);
    return list;
    }
    public void backtrack(List<List<Integer>> list, List<Integer> arr,int [] nums){
       if(arr.size() == nums.length){
        list.add(new ArrayList<>(arr));
       }
       else{
        for(int i=0; i<nums.length; i++){
            if(arr.contains(nums[i])) continue;
            arr.add(nums[i]);
            backtrack(list , arr, nums);
            arr.remove(arr.size()-1);
        }
        }
    }
}