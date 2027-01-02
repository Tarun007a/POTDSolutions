package GFG;

class Solution {
    private int[] getPrevGreater(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];

        Stack<Integer> st = new Stack<>();

        st.push(-1);

        for(int i = 0; i < n; i++) {
            while(st.peek() != -1 && arr[st.peek()] <= arr[i]) st.pop();
            result[i] = st.peek();
            st.push(i);
        }
        return result;
    }

    private int[] getNextGreater(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];

        Stack<Integer> st = new Stack<>();

        st.push(n);

        for(int i = n-1; i >= 0; i--) {
            while(st.peek() != n && arr[st.peek()] < arr[i]) st.pop();
            result[i] = st.peek();
            st.push(i);
        }
        return result;
    }

    public int countSubarrays(int[] arr, int l, int r) {
        int n = arr.length;
        int result = 0;

        int[] prevGreater = getPrevGreater(arr);
        int[] nextGreater = getNextGreater(arr);

        // System.out.println(Arrays.toString(prevGreater));
        // System.out.println(Arrays.toString(nextGreater));

        for(int i = 0; i < n; i++) {
            if(arr[i] >= l && arr[i] <= r) {
                int left = i - prevGreater[i];
                int right = nextGreater[i] - i;

                result += left * right;
            }
        }

        return result;
    }
}




































