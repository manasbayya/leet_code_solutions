class Solution {
    public boolean canConstruct(String ran, String mag) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        for(char c : ran.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0)+1);
        }
        HashMap<Character, Integer> map2  = new HashMap<>();
        for(char n : mag.toCharArray()){
            map2.put(n, map2.getOrDefault(n, 0)+1);
        }

        for(char v : map1.keySet()){
            if(map2.getOrDefault(v, 0) < map1.get(v)){
                return false;
            }

        }
        return true;







       
       
       
        /*if(map2.containsKey(map1)){
            return true;
        }
        return false;*/

        
    }
}