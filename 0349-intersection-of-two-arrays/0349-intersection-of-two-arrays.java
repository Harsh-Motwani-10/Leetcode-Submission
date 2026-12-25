class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for(int ele: nums1){
            set.add(ele);
        }
        ArrayList<Integer> res = new ArrayList<>();
        for(int ele:nums2){
            if(set.contains(ele)) {
            res.add(ele);
            set.remove(ele);  //to remove duplicates
            }
        }
        int[]ans = new int[res.size()];
    for(int i=0; i<res.size(); i++){
        ans[i]=res.get(i);
    }
    return ans;
    }
}