class Solution {
    public boolean isPalindrome(String s) {

        StringBuilder sb = new StringBuilder();

        for(char c : s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sb.append(c);
            }
        }
        String clean = sb.toString().toLowerCase();
        //System.out.println(sb);

        int left = 0;
        int right = clean.length()-1;
        while(left <= right){
            if(clean.charAt(left) != clean.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}