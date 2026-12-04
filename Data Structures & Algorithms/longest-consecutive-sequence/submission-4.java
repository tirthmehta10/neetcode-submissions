class Solution {
    public int longestConsecutive(int[] nums) {
        // Edge case: if nums is empty
        if (nums.length == 0) {
            return 0;
        }

        Set<Integer> s = new HashSet<>();
        for (int n : nums) {
            s.add(n);
        }

        int maxCount = 0;
        for (int n : s) {
            // Check if 'n' is the start of a sequence
            if (!s.contains(n - 1)) {
                int currentNum = n;
                int count = 1;

                // Count consecutive numbers starting from 'n'
                while (s.contains(currentNum + 1)) {
                    currentNum += 1;
                    count += 1;
                }

                // Update maxCount with the longest sequence found so far
                maxCount = Math.max(maxCount, count);
            }
        }

        return maxCount;
    }
}
