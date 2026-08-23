class RemoveDupInSortedArray {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int k=0;
        int[] dup=nums.clone();
        for(int i=0;i<nums.length;i++)
        {
           boolean added=set.add(dup[i]);
           if(added==true)
           {
            nums[k]=dup[i];
            k++;
           }
        }
        return k;
    }
}
