class Solution {
    public boolean isAnagram(String s, String t) {     
        HashMap<Character, Integer>map1 = new HashMap<>();
        for(char c : s.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }
        
        HashMap<Character, Integer>map2 = new HashMap<>();
        for(char n : t.toCharArray()){
            map2.put(n, map2.getOrDefault(n, 0) + 1);
        }

       return map1.equals(map2);

        /* if(map1.equals(map2)){
            return true;
        }
        return false;*/

       
        
        
        /*int[] arr = new int[26];
        for(int i = 0; i < s.length(); i++){
            arr[s.charAt(i) - 'a']++;
        }
        for(int j = 0; j < t.length(); j++){
            arr[t.charAt(j) - 'a']--;
        }
        for(int a : arr){
            if(a != 0){
                return false;
            }
        }
        return true;
*/











        /*
        int arr[] = new int[26];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            int index = ch - 97;
            
            arr[index]++;
        }
         for(int i = 0; i < t.length(); i++){
            char ch = t.charAt(i);
            int index = ch - 97;
          
            arr[index]--;
        }
        for(int ele : arr){
            if(ele !=0){
                return false;
            }    
        }
        return true;*/
        
    }
}