class Solution {
    public int[] intersection(int[] n1, int[] n2) {
        HashSet<Integer>set = new HashSet<>();

        // adding n1 to hash set
        for(int n : n1){
            set.add(n);
        }
        HashSet<Integer>res = new HashSet<>();
        for(int num : n2){
            if(set.contains(num)){
                res.add(num);
            }
        }
        int[] ans = new int[res.size()];
        int i = 0;
        for(int val : res){
            ans[i++] = val;
        }
        return ans;
    }
}