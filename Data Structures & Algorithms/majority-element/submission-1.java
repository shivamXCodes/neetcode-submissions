class Solution {
    public int majorityElement(int[] nums) {
        int count = 1;
        int candidate = nums[0];
        int curr=nums[0];
        for(int i=1;i<nums.length;i++){
            curr = nums[i];
            if(curr==candidate){
                count++;
            }else{
                count--;
            }
            if(count==0){
                candidate = curr;
                count = 1;
            }
            
        }
        return candidate;
    }
}