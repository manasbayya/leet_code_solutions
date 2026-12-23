class Solution {
    public void moveZeroes(int[] nums) {
        int slow = 0;        
        for(int fast = 0; fast < nums.length; fast++){
            if(nums[fast] != 0){
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
              
        }
  
        
       























        /*int n = nums.length;
        int j = -1;

      
        for(int i = 0; i < n; i++){
            if(nums[i] == 0){
                j = i;
                break;
            }
        }
          if(j == -1){
            return;
        }
        
        for(int i = j + 1; i < n; i++){
            if(nums[i] != 0){
                //swapping
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
        while(j < n){
            nums[j] = 0;
            j++;
        }*/
        
    }
}