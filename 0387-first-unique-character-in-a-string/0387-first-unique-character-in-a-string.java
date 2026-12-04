class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer>map = new HashMap<>();
        for(char c : s.toCharArray()){
            if(map.containsKey(c)){
            map.put(c,map.getOrDefault(c,0)+1);
            }
            else{
                map.put(c, 1);
            }
        }
        for(int i = 0; i <= s.length() - 1; i++){
            if(map.get(s.charAt(i))==1){
                return i;
            }
        }

        return -1;
    }
}