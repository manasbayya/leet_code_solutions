class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer>map = new HashMap<>();
        //frequency how many times occuring
        for(char c : s.toCharArray()){
            if(map.containsKey(c)){
                map.put(c,map.getOrDefault(c,0)+1);
            }
            else{
                map.put(c,1);
            }
        }
        //by default==8ms
        int target = map.get(s.charAt(0));
        for(int count : map.values()){
            if(count !=target){
                return false;
            }

        }
        return true;


       /* //my thougth 17ms
        for(int i = 1; i < s.length(); i++){
            if(!map.get(s.charAt(0)).equals(map.get(s.charAt(i)))){
                return false;
            }
        }

        return true;*/
    }
}