class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Set<Integer> s = new HashSet<>();
        for (int n : nums) {
            s.add(n);
        }

        int maxCount = 0;
        for (int n : s) {
            if (!s.contains(n - 1)) {
                int currentNum = n;
                int count = 1;

                while (s.contains(currentNum + 1)) {
                    currentNum += 1;
                    count += 1;
                }
                maxCount = Math.max(maxCount, count);
            }
        }

        return maxCount;
    }
}
