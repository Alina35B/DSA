class ProductsExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int[] products=new int[nums.length];
        int pr=1,z=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
             pr*=nums[i];
            else
             z++;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(z==1){
            if(nums[i]==0)
             products[i]=pr;
            else
             products[i]=0;}
            else if(z==0)
            {
              products[i]=pr/nums[i];
            }
            else
            { 
                products[i]=0;
            }
        }
        return products;
    }
}  
