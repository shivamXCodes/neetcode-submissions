class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>hm = new HashMap<>();

        for(int i=0;i<strs.length;i++){
            char[]arr = strs[i].toCharArray();
            Arrays.sort(arr);
        if (!hm.containsKey(String.valueOf(arr))) {
          hm.put(String.valueOf(arr), new ArrayList<>());
         }   
         hm.get(String.valueOf(arr)).add(strs[i]); 
        }    
        List<List<String>>list = new ArrayList<>(hm.values());
        return list;
    }
}
