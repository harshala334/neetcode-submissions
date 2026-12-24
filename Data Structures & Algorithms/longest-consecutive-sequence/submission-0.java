class Solution {
    public int longestConsecutive(int[] nums) {
       Set<Integer> s=new HashSet<>();
       for (int x:nums) s.add(x);
       int longest=0;
       for(int x:s){
        if(!s.contains(x-1)){
            int length=1;
            while(s.contains(x+length)){
                length++;
            }
            longest=Math.max(length,longest);
        }
       } 
       return longest;
    }
}
