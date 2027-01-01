package array;

// Find second largest distinct element in O(n) time, O(1) space (no sorting needed)
public class SecondLargestElement {
    public static void main(String[] args) {
        int[] nums = {12, 35, 1, 10, 34, 35};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int n : nums) {
            if (n > largest) {
                secondLargest = largest;
                largest = n;
            } else if (n > secondLargest && n != largest) {
                // n != largest handles duplicate max values
                secondLargest = n;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Second largest: " + secondLargest); // 34
        }
    }
}
