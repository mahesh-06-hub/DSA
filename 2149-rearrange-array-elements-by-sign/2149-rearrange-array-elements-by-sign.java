class Solution {
    public int[] rearrangeArray(int[] nums) {
        // ArrayList<Integer> even=new ArrayList<>();
        // ArrayList<Integer> odd=new ArrayList<>();
        // for(int i:nums)
        // {
        //     if(i>0)
        //     even.add(i);
        //     else
        //     odd.add(i);
        // }
        // int k=0;
        // for(int i=0;i<nums.length;i=i+2)
        // {
        //    nums[i]=even.get(k);
        //    nums[i+1]=odd.get(k);
        //    k++;
        // }
        // return nums;
        int res [] =new int[nums.length];
        int pos=0;
        int neg=1;
        for(int i=0;i<nums.length;i++)
        {
           if(nums[i]>0)
           {
            res[pos]=nums[i];
            pos+=2;
           }
           else
           {
            res[neg]=nums[i];
            neg+=2;
           }
        }
        return res;
    }
}