class Solution {
    public int removeDuplicates(int[] nums) {
        int slow = 0;
        for(int fast = 1; fast < nums.length; fast++){
            if(nums[fast] != nums[slow]){
               slow++;
               nums[slow] = nums[fast] ;
               
            }
        }
        return slow + 1;











        
        /*int prev = 0, crr = 1;
        while(crr<nums.length){
        if(nums[prev] == nums[crr]){
            crr++;
        }
        else{
            nums[prev+1] = nums[crr];
            crr++;
            prev++;
        }
        }
        return prev+1;*/
        
    }
}