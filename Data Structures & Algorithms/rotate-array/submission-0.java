class Solution {
    public void rotatebyone(int []nums){
        int []res = new int[nums.length];
        res[0] = nums[nums.length-1];
        for(int i=0;i<nums.length-1;i++){
            res[i+1] = nums[i];
        }
        // for(int i=0;i<)
        for(int i=0;i<nums.length;i++){
            nums[i] = res[i];
        }
    }
    public void rotate(int[] nums, int k) {
        for(int i=0;i<k;i++){
            rotatebyone(nums);
        }
    }
}