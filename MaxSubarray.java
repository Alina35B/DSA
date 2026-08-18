class MaxSubarray {
    public int maxSubArray(int[] nums) {
        int res=nums[0],cur,n=nums.length;
        for(int i=0;i<n;i++)
        {
            cur=0;
            for(int j=i;j<n;j++)
            {
                cur+=nums[j];
                res=Math.max(res,cur);
            }
        }
        return res;
    }
}
