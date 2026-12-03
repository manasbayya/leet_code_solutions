class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap<Integer, String>map = new HashMap<>();

        for(int i = 0; i < names.length; i++){
            map.put(heights[i], names[i]);
        }
        Arrays.sort(heights);
        String[] res = new String[names.length];
        int index = 0;
        for(int i = names.length-1; i >= 0; i--){
            res[index] = map.get(heights[i]);
            index++;
        }
        return res;


        /*for(char c : names.toCharArray()){
            for(int h : heights){
            if(map.contains(c) ){
                map.put(names, height)

            }
            else{


            }
        }*/
        }
        
    }
