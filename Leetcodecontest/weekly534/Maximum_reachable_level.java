package Leetcodecontest.weekly534;

class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(true) {
            if(x == 100) return x;

            if(x < 70) {
                if(t < fastRate) return x;
                t -= fastRate;
            }
            else {
                if(t < slowRate) return x;
                t -= slowRate;
            }
            x++;
        }
    }
}