class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int m;
        m = (n%2 == 0) ? (m = n/2) : (m = n / 2 + 1);

        HashMap<Integer,Integer>map = new HashMap<>();
        for(int c : nums){
           map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(int key : map.keySet())
        if(map.get(key) >= m){
            return key;
        
        }
        return -1;

       /* HashSet<Integer>res = new HashSet<>();
        int[] ans = new int[map.size()];
        int i = 0;
        for(int p : map.values){
        if(map.containsValue(p) > m){
            ans[i] += n;
            i++;
         }
        }
        return ans;*/
      
    
        
    }
}