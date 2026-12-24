public class SecondLargest {
    public int secondLargestElement(int[] nums) {
     long max1=Long.MIN_VALUE;
      long max2=Long.MIN_VALUE;
      for(int x:nums)
      {
        if(x>max1)
        {
         max2=max1;
          max1=x;
        }
        else if(x>max2 && x<max1)
        max2=x;
      }
      if(max2==Long.MIN_VALUE)
      max2=-1;
      return (int)(max2);
    }
}
