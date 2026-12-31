class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Step 1: Always run Binary Search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int totalLeft = (m + n + 1) / 2;

        // low and high represent HOW MANY elements we take from nums1 (0 up to m)
        int low = 0;
        int high = m;

        while (low <= high) {
            int cut1 = low + (high - low) / 2; // count of elements from nums1
            int cut2 = totalLeft - cut1;       // remaining count from nums2

            // Grab the 4 elements right next to the two cuts
            int left1  = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];

            int left2  = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];

            // Check if the partition is valid
            if (left1 <= right2 && left2 <= right1) {
                if ((m + n) % 2 == 1) {
                    // Odd total elements: extra middle element is on the left
                    return Math.max(left1, left2);
                } else {
                    // Even total elements: average of the two middle elements
                    return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
                }
            } else if (left1 > right2) {
                // Took too many elements from nums1 -> shift cut1 left
                high = cut1 - 1;
            } else {
                // Took too few elements from nums1 -> shift cut1 right
                low = cut1 + 1;
            }
        }

        return 0.0;
    }
}