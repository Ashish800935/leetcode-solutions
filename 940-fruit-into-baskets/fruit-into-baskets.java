class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int l = 0;
        int r = 0;
        int ans = 0;
        while (r < fruits.length) {
            int a = fruits[r];
            map.put(a, map.getOrDefault(a, 0) + 1);
            while (map.size() > 2) {
                map.put(fruits[l], map.get(fruits[l]) - 1);
                if (map.get(fruits[l]) == 0) {
                    map.remove(fruits[l]);
                }
                l++;
            }
            r++;
            ans = Math.max(ans, r - l );

        }
        return ans;
    }
}