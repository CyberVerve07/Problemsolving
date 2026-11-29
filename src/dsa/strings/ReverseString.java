package dsa.strings;

public class ReverseString {
    public static void main(String[] args) {
        String input = "hello";
        String result = reverse(input);
        System.out.println(result); // Output: olleh
    }

    public static String reverse(String s) {
        if (s == null) return null;

        char[] arr = s.toCharArray();
        int left = 0, right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        return new String(arr);
    }
}