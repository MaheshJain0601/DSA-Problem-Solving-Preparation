class Solution {
    public long maxProduct(int[] nums) {
        int maxElement = Integer.MIN_VALUE;
        int secondMaxElement = Integer.MIN_VALUE;

        for (int index = 0; index < nums.length; ++index) {
            int absValue = Math.abs(nums[index]);
            if (absValue > maxElement) {
                secondMaxElement = maxElement;
                maxElement = absValue;
            } else if (absValue > secondMaxElement) {
                secondMaxElement = absValue;
            }
        }
        return 100000L * maxElement * secondMaxElement;
    }
}