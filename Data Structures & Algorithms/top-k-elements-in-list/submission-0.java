class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        List<HashMap.Entry<Integer,Integer>>list = new ArrayList<>(hm.entrySet());

        list.forEach((x)->System.out.println(x));
        list.sort((x,y)-> y.getValue()-x.getValue());

        int []res = new int[k];

        for(int i=0;i<k;i++){
            res[i] = list.get(i).getKey();
        }
        return res;
    }
}
