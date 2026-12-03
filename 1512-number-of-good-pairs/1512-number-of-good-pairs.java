class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int num :nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);

            }
            else{
                map.put(num, 1);
            }
        }
        int sum = 0;
        for(int x : map.values()){
            sum += x*(x-1)/2;
        }
        return sum;


       /* without hash table
       int n = nums.length;
        int count = 0;
        for(int  i = 0; i < n; i++){
             for(int j = i+1; j < n; j++){
                if(nums[i] == nums[j]){
                    count++;
                }
            }
        }
        return count;*/
        
    }
}