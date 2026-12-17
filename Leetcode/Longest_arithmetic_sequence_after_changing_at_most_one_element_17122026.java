package Leetcode;

// leetcode - 3872
// tc - O(n), sc - O(n)
class Solution {

    class Node {
        int num;
        int diff;
        int streak;

        public Node(int num, int diff, int streak) {
            this.num = num;
            this.diff = diff;
            this.streak = streak;
        }
    }

    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int result = 2;

        Node[] arr = new Node[n];

        arr[n - 1] = new Node(nums[n - 1], 0, 1);

        for (int i = n - 2; i >= 0; i--) {
            int currDiff = nums[i + 1] - nums[i];

            if (i + 1 < n - 1 && currDiff == arr[i + 1].diff) {
                arr[i] = new Node(nums[i], currDiff, arr[i + 1].streak + 1);
            }
            else {
                arr[i] = new Node(nums[i], currDiff, 2);
            }
        }

        result = Math.max(result, Math.min(n, arr[1].streak + 1));

        int curr = 1;
        int diff = 0;

        for (int i = 1; i < n; i++) {
            result = Math.max(result, Math.min(n, curr + 1));

            if (i == n - 1) break;

            int rightDiff = arr[i + 1].diff;
            int rightStreak = arr[i + 1].streak;

            result = Math.max(result, Math.min(n, rightStreak + 1));

            if (diff == rightDiff &&
                    nums[i + 1] - nums[i - 1] == 2 * diff) {

                result = Math.max(result, curr + 1 + rightStreak);
            }

            if (curr >= 2 &&
                    nums[i + 1] - nums[i - 1] == 2 * diff) {

                result = Math.max(result, curr + 2);
            }

            if (rightStreak >= 2 &&
                    nums[i + 1] - nums[i - 1] == 2 * rightDiff) {

                result = Math.max(result, rightStreak + 2);
            }

            int currDiff = nums[i] - nums[i - 1];

            if (curr == 1 || currDiff != diff) {
                curr = 2;
                diff = currDiff;
            }
            else curr++;
        }

        return Math.min(result, n);
    }
}