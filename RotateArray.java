class RotateArray {
    public void rotate(int[] nums, int k) {
        int[] dup=nums.clone();
        k=k%nums.length;
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=dup[(i-k+nums.length)%nums.length];
        }
    }
}
