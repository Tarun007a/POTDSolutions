package Leetcode;

// leetcode - 1201
// tc - O(log(2 * 10^9), sc - O(1)
class Solution {
    private long gcd(long a, long b) {
        while(b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a * b) / gcd(a, b);
    }

    private long lcm(long a, long b, long c) {
        long lcm1 = lcm(a, b);
        return lcm(lcm1, c);
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        int hi = 2000000000;
        int lo = 1;
        int result = 0;

        long lcmAB = lcm(a, b);
        long lcmAC = lcm(a, c);
        long lcmBC = lcm(b, c);
        long lcmABC = lcm(a, b, c);

        while(lo <= hi) {
            int mid = hi - (hi - lo) / 2;

            int count = mid / a + mid / b + mid / c;

            count -= mid / lcmAB;
            count -= mid / lcmAC;
            count -= mid / lcmBC;

            count += mid / lcmABC;

            if(count == n) {
                result = mid;
                break;
            }

            if(count > n) hi = mid-1;
            else lo = mid+1;
        }

        // System.out.println(result);

        int num1 = a * (result / a);
        int num2 = b * (result / b);
        int num3 = c * (result / c);

        if(num1 >= num2 && num1 >= num3) return num1;
        else if(num2 >= num1 && num2 >= num3) return num2;
        return num3;
    }
}