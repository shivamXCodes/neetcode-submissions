class Solution {
    public int removeDuplicates(int[] nums) {
        int total = 0;
        int j=1;
        int i=0;

        while(j<nums.length){
            if(nums[j]!=nums[i]){
                i++;
                nums[i] = nums[j];
            }
            j++;
        }
        return i+1;
    }
}