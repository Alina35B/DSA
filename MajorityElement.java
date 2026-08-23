class MajorityElement {
    public int majorityElement(int[] nums) {
        int majority=nums.length/2,count=0,max=0;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                {count++;
                max=nums[i];}
            }
            if(count>majority)
             return max;
            }
        return 0;
    }
}
