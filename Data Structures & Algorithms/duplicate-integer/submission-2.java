class Solution {
    public boolean hasDuplicate(int[] nums) {
       var mapping= new HashSet<>();
       for(int i=0; i<nums.length;i++){
        mapping.add(nums[i]);
       } 

       for(int i=0;i<nums.length;i++){
        if(!mapping.contains(nums[i])){
            return true;
        }
        mapping.remove(nums[i]);
       }
       return false;
    }
}