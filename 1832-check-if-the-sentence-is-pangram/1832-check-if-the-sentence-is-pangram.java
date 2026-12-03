class Solution {
    public boolean checkIfPangram(String sen) {
        HashSet<Character>seen = new HashSet<>();
        for(char c :sen.toCharArray()){
            seen.add(c);
        }
        if(seen.size() == 26){
            return true;
        }
        return false;


        
    }
}