class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       
        HashMap<String,List<String>>hm = new HashMap<>();
        for(int i=0;i<strs.length;i++){

            char []str = strs[i].toCharArray();
            Arrays.sort(str);
            String sortedkey = new String(str);
            if(!hm.containsKey(sortedkey)){
                hm.put(sortedkey,new ArrayList<>());
            }
            hm.get(sortedkey).add(strs[i]);
        }
        //  List<List<String>> mainList = new List<>();
         List<List<String>> result = new ArrayList<>(hm.values());
         return result;
    }
}
