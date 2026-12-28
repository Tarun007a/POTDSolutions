package GFG;

// tc - O(n), sc - O(n)
class Solution {
    private int[] getPrevSmaller(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];

        Stack<Integer> st = new Stack<>();
        st.push(-1);

        for(int i = 0; i < n; i++) {
            while(st.peek() != -1 && arr[st.peek()] >= arr[i]) st.pop();
            result[i] = st.peek();
            st.push(i);
        }
        return result;
    }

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

    private int[] getNextSmaller(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];

        Stack<Integer> st = new Stack<>();
        st.push(n);

        for(int i = n-1; i >= 0; i--) {
            while(st.peek() != n && arr[st.peek()] > arr[i]) st.pop();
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

    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        int result = 0;

        int[] prevSmaller = getPrevSmaller(arr);
        int[] prevGreater = getPrevGreater(arr);
        int[] nextSmaller = getNextSmaller(arr);
        int[] nextGreater = getNextGreater(arr);

        // System.out.println(Arrays.toString(prevSmaller));
        // System.out.println(Arrays.toString(nextSmaller));
        // System.out.println(Arrays.toString(prevGreater));
        // System.out.println(Arrays.toString(nextGreater));

        for(int i = 0; i < n; i++) {
            int left = i - prevSmaller[i];
            int right = nextSmaller[i] - i;


            int minTime = left * right;

            left = i - prevGreater[i];
            right = nextGreater[i] - i;
            int maxTime = left * right;

            result += (maxTime - minTime) * arr[i];
        }

        return result;
    }
}












