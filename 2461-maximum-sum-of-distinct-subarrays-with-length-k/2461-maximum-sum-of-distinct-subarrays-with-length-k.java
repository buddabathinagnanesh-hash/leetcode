
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        int left = 0;
        long sum = 0;
        long maxSum = 0;

        int[] freq = new int[100001];
        int duplicateCount = 0;

        for (int right = 0; right < nums.length; right++) {

            // 1. Add current element
            int current = nums[right];

            freq[current]++;
            sum += current;

            // 2. Detect duplicate
            if (freq[current] == 2) {
                duplicateCount++;
            }

            // 3. Maintain window size k
            while (right - left + 1 > k) {

                int removed = nums[left];

                // Remove duplicate if frequency was 2
                if (freq[removed] == 2) {
                    duplicateCount--;
                }

                freq[removed]--;
                sum -= removed;

                left++;
            }

            // 4. Check if window is valid
            if (right - left + 1 == k && duplicateCount == 0) {

                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}
