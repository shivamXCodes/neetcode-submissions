class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prodleft = 1;
        int prodright = 1;

        int []left = new int[nums.length];
        int []right = new int[nums.length];

        left[0] = 1;
        right[nums.length-1] = 1;
        for(int i=1;i<nums.length;i++){
            left[i] = nums[i-1]*prodleft;
            prodleft = prodleft*nums[i-1];         
        }
       
        for(int i=nums.length-2;i>=0;i--){
            right[i] = nums[i+1]*prodright;
            prodright = prodright * nums[i+1];
        }
      
        for(int i=0;i<nums.length;i++){
            nums[i] = left[i]*right[i];
        }
    return nums;
    }
}