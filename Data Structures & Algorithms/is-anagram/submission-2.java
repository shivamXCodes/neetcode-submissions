class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int[] arr1 = new int[256];
        int []arr2 = new int[256];
        for(int i=0;i<s.length();i++){
            arr1[s.charAt(i)]+=1;
            arr2[t.charAt(i)]+=1;
        }
        for(int i=0;i<124;i++){
            if(arr1[i]!=arr2[i]){
                return false;
            }
        }
        return true;
    }
}
