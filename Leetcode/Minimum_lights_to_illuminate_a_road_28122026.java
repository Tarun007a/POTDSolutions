package Leetcode;

// leetcode - 3964
// tc - O(n), sc - O(n)
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] isLight = new int[n+1];
        int result = 0;

        for(int i = 0; i < n; i++) {
            if(lights[i] == 0) continue;

            int st = Math.max(0, i - lights[i]);
            int end = Math.min(n-1, i + lights[i]);

            isLight[st]++;
            isLight[end+1]--;
        }

        for(int i = 1; i < n; i++) {
            isLight[i] += isLight[i-1];
        }

        for(int i = 0; i < n; i++) {
            if(isLight[i] == 0) {
                result++;

                for(int j = i; j < n && j < i+3; j++) {
                    isLight[j] = 1;
                }
            }
        }
        return result;
    }
}