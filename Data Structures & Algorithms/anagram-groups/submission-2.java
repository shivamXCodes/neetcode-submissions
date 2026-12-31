class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> hm = new HashMap<>();
        
        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String key=new String(chars);
            if (hm.containsKey(key)) {
                ArrayList<String> ar = hm.get(key);
                ar.add(strs[i]);
            }else{
                ArrayList<String> arr = new ArrayList<>();
                arr.add(strs[i]);
                hm.put(key, arr);
            }
        }
        return new ArrayList<>(hm.values());
    }
}
