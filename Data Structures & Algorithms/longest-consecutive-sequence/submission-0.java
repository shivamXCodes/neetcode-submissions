class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
       HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
        }
        List<Integer>list = new ArrayList<>(hs);
        int longest = 1;
        list.sort(null);
        int count = 1;

        for(int i=1;i<list.size();i++){
            if(list.get(i)-list.get(i-1)==1){
                count++;
            }else{
                count=1;
            }
            if(longest<count){
                longest = count;
            }
        }
        return longest;
    }
}
