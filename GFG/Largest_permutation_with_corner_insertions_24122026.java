package GFG;

// tc - O(n), sc - O(n)
class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> dq = new ArrayDeque<>();

        for(int ele : arr) {
            if(dq.isEmpty() || dq.getFirst() <= ele) dq.addFirst(ele);
            else dq.addLast(ele);
        }

        return new ArrayList<>(dq);
    }
}