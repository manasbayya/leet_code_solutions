class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sb.append(c);
            }
        }
        String clean = sb.toString().toLowerCase();

        int low = 0;
        int high = sb.length()-1;

        while(low <= high){
            if(clean.charAt(low) != clean.charAt(high)){
                return false;
            }
            low++;
            high--;
        }
        return true;



        
    }
}