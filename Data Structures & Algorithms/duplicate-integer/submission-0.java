
class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        if(nums.length==0){
            return false;
        }
       
        for(int a:nums){
            if(set.contains(a)){
                return true;
            }
            else{
                set.add(a);
            }
        }
        return false;
    }
}