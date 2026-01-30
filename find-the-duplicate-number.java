class Solution {
    public int findDuplicate(int[] nums) {
        HashSet <Integer> set= new HashSet<>();
        int dup=0;
        for(int num:nums){
            if(!set.add(num)){
                dup=num;
            }
        }
        return dup;        
    }
}