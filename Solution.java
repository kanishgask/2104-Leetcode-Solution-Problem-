
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMax(nums) - sumSubarrayMin(nums);
    }

    private long sumSubarrayMax(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            while (top != -1 &&
                   (i == n || nums[stack[top]] < nums[i])) {

                int mid = stack[top--];
                int left = top == -1 ? -1 : stack[top];

                long leftCount = mid - left;
                long rightCount = i - mid;

                sum += (long) nums[mid] * leftCount * rightCount;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sum;
    }

    private long sumSubarrayMin(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            while (top != -1 &&
                   (i == n || nums[stack[top]] > nums[i])) {

                int mid = stack[top--];
                int left = top == -1 ? -1 : stack[top];

                long leftCount = mid - left;
                long rightCount = i - mid;

                sum += (long) nums[mid] * leftCount * rightCount;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sum;
    }
}
