class Solution {
    public boolean hasDuplicate(int[] nums) {
       int len = nums.length;
        for(int i = 0; i<len; i++){
            int n = nums[i];
            for(int j = i+1; j<len; j++){
                if(nums[j] == n){
                    return true;
                }
                
            }
        }
        return false;
    }
}