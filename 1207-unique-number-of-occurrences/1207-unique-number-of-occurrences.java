class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap <Integer,Integer> map = new HashMap<>();

        for(int ele : arr){
            if(map.containsKey(ele) == true){
                int prev_count = map.get(ele);
                map.put(ele, prev_count+1);
            }else{
                map.put(ele, 1);
              
            }
        }
        HashSet<Integer> seenCounts = new HashSet<>();

for (int count : map.values()) {
    // If set.add(count) returns false, we already saw this exact frequency!
    if (!seenCounts.add(count)) {
        return false;
    }
}

return true;
        
    }
}