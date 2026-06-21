class Solution {
    public int longestConsecutive(int[] nums) {
        int maxRes = Integer.MIN_VALUE;
         if (nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            int res=1;
            int start=nums[i];
            for (int j=i+1;j<nums.length;j++){
                if(nums[j]-start==1){
                    start=nums[j];
                    res++;
                }
            }
            maxRes=Math.max(maxRes,res);
        }
       return maxRes==Integer.MIN_VALUE?1:maxRes;
    }
}


// 2,20,4,10,3,4,5

