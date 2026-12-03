class Solution {
    
    public int removeElement(int[] nums, int val) {
        int count = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==val){
                count++;
            }
        }
        int x = 0;
        int i = 0;
        for(i=0;i<nums.length;i++){
            if(nums[i]==val){
                continue;
            }
            else{
                nums[x++]=nums[i];
            }
        }
        while(i<nums.length){
            nums[i] = val;
            i++;
        }
        return nums.length-count;
    }
}