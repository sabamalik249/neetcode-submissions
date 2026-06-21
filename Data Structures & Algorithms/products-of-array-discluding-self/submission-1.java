class Solution {
    public int[] productExceptSelf(int[] nums) {
        int zero=0;
        int prodWithout0=1;
        for(int n: nums){
            
            if(n!=0){
               prodWithout0*=n;
            }else zero++;
        }
        
        int[] sol = new int[nums.length];
        if(zero>1)return sol;
        for(int i=0;i<nums.length;i++){
            if(zero>0){
                sol[i]=nums[i]==0?prodWithout0:0;
            }
            else {
                sol[i]=prodWithout0/nums[i];
            }
        }
        return sol;
    }
}  
