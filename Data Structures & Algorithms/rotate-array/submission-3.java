class Solution {
    public void rotate(int[] nums, int k) {

        int i=0;
        int j=nums.length-1;
        k = k%(nums.length);
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
        int fs=0;
        int fe=k-1;
        int ss = k;
        int se = nums.length-1;

        while(fs<fe){
            int temp = nums[fs];
            nums[fs] = nums[fe];
            nums[fe] = temp;
            fs++;
            fe--;
        } 
         while(ss<se){
            int temp = nums[ss];
            nums[ss] = nums[se];
            nums[se] = temp;
            ss++;
            se--;
        } 

    }
}