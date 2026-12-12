class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer>seen = new HashSet<>();
        for(int n : nums){
            if(seen.contains(n)){
                return true;
            }
            else{
                seen.add(n);
            }
        }
        return false;














        /*HashMap<Integer,Integer>map = new HashMap<>();

        for(int n : nums){
            map.put(n,map.getOrDefault(n, 0) + 1);
        }
        if(map.containsValue() == 2){
            return true;
        }
        return false;*/















        /*HashSet<Integer>set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }

        if(set.equals(nums)){
            return false;
        }
        return true;*/
        
        
    }
}