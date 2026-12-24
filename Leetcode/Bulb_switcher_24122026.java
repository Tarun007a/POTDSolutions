package Leetcode;

// leetcode - 319
// tc - O(1), sc - O(1)
// In general, the fast inverse square root algorithm is used to compute the square root of a number ~ O(1)

// the main idea here is if the nth number of bulb have odd factors then it will
// be on and in case of even factor it will be off and the divisors are live
// x * y -> n
// and all the divisors are always like x * y -> n
// case 1: x and y are different so the pair of divisors make total divisors even
// thus we can say that the divisors are even and so the bulb will be always off

// case 2 : x and y are equal let say 4 * 4 -> this means divisors are equal for
// perfect square number so all the perfect squre bulb will have odd factors and
// thus the bulb will be on
// now we just need to find how many perfect squares exist in range 1 to n
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
