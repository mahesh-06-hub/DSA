class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> even=new ArrayList<>();
        ArrayList<Integer> odd=new ArrayList<>();
        for(int i:nums)
        {
            if(i>0)
            even.add(i);
            else
            odd.add(i);
        }
        int k=0;
        for(int i=0;i<nums.length;i=i+2)
        {
           nums[i]=even.get(k);
           nums[i+1]=odd.get(k);
           k++;
        }
        return nums;
    }
}