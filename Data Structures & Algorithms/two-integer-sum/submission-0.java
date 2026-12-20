class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> p=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int diff=target-num;
            if(p.containsKey(diff)){
                return new int [] {p.get(diff),i};
            }
            p.put(num,i);
        }
        return new int []{};
    }
}
