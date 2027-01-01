package Leetcode;

// leetcode - 278
// tc - log(n), sc - O(1)

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lo = 0;
        int hi = n;
        int result = n;

        while(lo <= hi) {
            int mid = lo - (lo - hi) / 2;

            if(isBadVersion(mid)) {
                result = mid;
                hi = mid - 1;
            }
            else lo = mid + 1;
        }
        return result;
    }
}