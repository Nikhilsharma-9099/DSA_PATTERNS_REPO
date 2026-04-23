import java.util.List;

class Solution {

    // Generic code for two-pointer traversal
    public void twoPointer(List<Integer> arr) {

        // Initialize left and right to the ends of the array
        int left = 0;
        int right = arr.size() - 1;

        while (left < right) {
            int leftVal = arr.get(left);
            int rightVal = arr.get(right);

            // Check if the left pointer should be incremented
            if (incrementLeft(leftVal, rightVal)) {
                // Increment the left pointer by some steps
                left += leftStep(leftVal, rightVal);
            }

            // Check if the right pointer should be decremented
            if (decrementRight(leftVal, rightVal)) {
                // Decrement the right pointer by some steps
                right -= rightStep(leftVal, rightVal);
            }
        }
    }

    // Decide whether to move the left pointer
    private boolean incrementLeft(int leftVal, int rightVal) {
        // Example condition: move left if sum < 10
        return (leftVal + rightVal < 10);
    }

    // Decide whether to move the right pointer
    private boolean decrementRight(int leftVal, int rightVal) {
        // Example condition: move right if sum > 10
        return (leftVal + rightVal > 10);
    }

    // Steps to move the left pointer
    private int leftStep(int leftVal, int rightVal) {
        return 1; // Example: move 1 step
    }

    // Steps to move the right pointer
    private int rightStep(int leftVal, int rightVal) {
        return 1; // Example: move 1 step
    }
}
