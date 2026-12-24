package GFG;

// tc - O(nlogn), sc - O(n)
class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        long sum = 0;
        int result = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> arr[b] - arr[a]);

        int j = 0;

        for(int i = 0; i < n; i++) {
            sum += arr[i];
            pq.add(i);

            long req = (i - j + 1) * (long)arr[pq.peek()];

            while(req - sum > (long)k) {
                sum -= arr[j];
                j++;

                while(pq.peek() < j) pq.remove();

                req = (i - j + 1) * (long)arr[pq.peek()];
            }

            result = Math.max(result, i - j + 1);
        }
        return result;
    }
}