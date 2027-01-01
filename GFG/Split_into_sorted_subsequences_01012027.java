package GFG;

// tc - O(nlogn), sc - O(n)
class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int result = 0;
        TreeMap<Integer, Integer> mp = new TreeMap<>();

        for(int ele : arr) {
            Integer num = mp.higherKey(ele);

            if(num == null) mp.put(ele, mp.getOrDefault(ele, 0) + 1);
            else {
                mp.put(ele, mp.getOrDefault(ele, 0) + 1);

                mp.put(num, mp.get(num)-1);
                if(mp.get(num) == 0) mp.remove(num);
            }
        }

        for(int i : mp.keySet()) result += mp.get(i);

        return result;
    }
}