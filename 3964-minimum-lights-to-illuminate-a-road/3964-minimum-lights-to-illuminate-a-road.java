class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        
        //Record missing bulbs
        for(int i=0; i<n; i++){
            if(lights[i]!=0){
                int start = Math.max(0, i-lights[i]);
                int end = Math.min(n-1, i+lights[i]);
                diff[start]++;
                diff[end+1]--;
            }
        }
        //clac prefix sum
        for(int i=1; i<n; i++){
            diff[i] += diff[i-1];
        }
        //place addional bulb by greedy
        int bulb = 0;
        int i = 0;

        while(i<n){
            if(diff[i]<=0){
                bulb++;
                i+=3;
            }
            else i++;
        }
        return bulb;
    }
}