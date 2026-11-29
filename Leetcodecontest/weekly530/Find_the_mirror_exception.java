package Leetcodecontest.weekly530;

class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums) set.add(num);

        for(int num : nums) {
            int temp = num;
            int r = 0;

            while(num > 0) {
                int digit = num % 10;
                r = r * 10 + digit;
                num /= 10;

            }

            if(!set.contains(r)) return temp;
        }
        return -1;
    }
}