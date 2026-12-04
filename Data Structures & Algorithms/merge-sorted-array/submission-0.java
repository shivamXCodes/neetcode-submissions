class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[]res = new int[m+n];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i<m && j<n){
            if(nums1[i] >= nums2[j]){
                res[k] = nums2[j];
                j++;
            }else{
                res[k] = nums1[i];
                i++;
            }
            k++;
        }
        while(i<m){
            res[k] = nums1[i];
            i++;
            k++;
        }
        while(j<n){
            res[k] = nums2[j];
            j++;
            k++;
        }
        int size = Math.max(nums1.length,nums2.length);
        for(m=0;m<size;m++){
            nums1[m] = res[m];
        }
    }
}