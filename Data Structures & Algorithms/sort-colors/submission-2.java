class Solution {
    public void sortColors(int[] nums) {
        HashMap<Integer,Integer>hm= new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        int num0 = hm.getOrDefault(0,0);
        int num1  = hm.getOrDefault(1,0);
        int num2 = hm.getOrDefault(2,0);

        for(int i=0;i<num0;i++){
            nums[i]=0;
        }
        for(int i=num0;i<num1+num0;i++){
            nums[i]=1;
        }
        for(int i=num0+num1;i<nums.length;i++){
            nums[i]=2;
        }
    }
}