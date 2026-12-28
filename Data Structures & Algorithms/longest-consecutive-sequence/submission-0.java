class Solution {
    public int longestConsecutive(int[] nums) {
        int MaxLength=0;
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                int count=1;
                while(set.contains(num+1)){
                    count++;
                    num++;
                }
            
            MaxLength=Math.max(MaxLength,count);
            }
        }
        return MaxLength;
    }
}
