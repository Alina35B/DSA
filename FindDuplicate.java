class FindDuplicate {
    public int findDuplicate(int[] nums) {
        Map<Integer,Integer> set=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(set.containsKey(nums[i]))
             return nums[i];
            else
             set.put(nums[i],i);
        }
        return 0;
    }
}
