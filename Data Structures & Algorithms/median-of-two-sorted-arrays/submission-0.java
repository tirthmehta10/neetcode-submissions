class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
         List<Integer> l1 = new ArrayList<>();

        for (int i = 0; i < nums1.length; i++) {
            l1.add(nums1[i]);
        }

        for (int j = 0; j < nums2.length; j++) {
            l1.add(nums2[j]);
        }

        Collections.sort(l1);

        int n = l1.size();

        if (n % 2 == 0) {
            return ((double) l1.get(n / 2 - 1) + l1.get(n / 2)) / 2.0;
        } else {
            return l1.get(n / 2);
        }
    }
}
