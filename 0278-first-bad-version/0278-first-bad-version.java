/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
       int left = 1;
       int r = n;
       int mid ;
       while(left < r)
       {
        mid =(left +(r-left)/2);
        if(isBadVersion(mid) == false)
        {
            left = mid +1;
        }
        else
        {
            r = mid ;
        }
       } 
       return left; 
    }
}