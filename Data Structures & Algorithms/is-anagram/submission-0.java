class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer>hm = new HashMap<>();
        for(int i=0;i<s.length();i++){
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<s.length();i++){
            hm.put(t.charAt(i),hm.getOrDefault(t.charAt(i),0)-1);
        }
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(hm.get(c)!=0){
                return false;
            }
        }
        return true;
    }
}
