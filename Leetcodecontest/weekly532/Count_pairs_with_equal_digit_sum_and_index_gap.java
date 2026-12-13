package Leetcodecontest.weekly532;

class Solution {
    private int getSum(int num) {
        int result = 0;

        while(num > 0) {
            result += num % 10;
            num = num / 10;
        }
        return result;
    }

    public int helper(int idx, int d, List<Integer> list) {
        int lo = 0;
        int hi = list.size() - 1;
        int result = -1;
        idx -= d;

        while(lo <= hi) {
            int mid = hi - (hi - lo) / 2;

            if(list.get(mid) <= idx) {
                result = mid;
                lo = mid+1;
            }
            else hi = mid-1;
        }
        return result + 1;
    }

    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long result = 0;
        HashMap<Integer, List<Integer>> mp = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int ele = nums[i];
            int digitSum = getSum(ele);

            if(!mp.containsKey(digitSum)) mp.put(digitSum, new ArrayList<>());
            else result += helper(i, d, mp.get(digitSum));

            mp.get(digitSum).add(i);
        }
        return result;
    }
}