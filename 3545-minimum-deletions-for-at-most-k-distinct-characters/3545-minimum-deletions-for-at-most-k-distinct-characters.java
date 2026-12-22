class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch =  s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        if(map.size()<=k) return 0; 

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int freq: map.values()){
            pq.add(freq);
        }
        int ans = 0;
        for(int i=0; i<map.size()-k; i++){
           ans += pq.remove();
        }
        return ans;
    }
}