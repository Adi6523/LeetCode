class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length,i,sum=0,tsum=0;
        for (i=0;i<n;i++){
            sum = (sum+nums[i]);
        }
        for (i=0;i<=n;i++){
            tsum = tsum+i;
        }
        return tsum-sum;
    }
}