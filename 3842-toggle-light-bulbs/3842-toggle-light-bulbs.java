class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();

        int[] arr = new int[101];
        for(int ele : bulbs){
            if(arr[ele]==0) arr[ele]=1;
            else arr[ele]=0;
        }
        
        for(int i = 0 ; i<arr.length; i++){
            if(arr[i]==1) ans.add(i);
        }
        return ans;
    }
}

/*
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int n = bulbs.size();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = bulbs.get(i);
        }
        Arrays.sort(arr);
        
        int i=0;
        while(i<n){
            int cnt = 1;
        while(i<n-1 && arr[i]==arr[i+1]){ 
            cnt++;
            i++;
        }
        if(cnt%2==1) ans.add(arr[i]);
         i++;
        }
        return ans;
    }
}
 */