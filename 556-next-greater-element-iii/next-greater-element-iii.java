
class Solution {
    public int nextGreaterElement(int n) {

        char[] arr = String.valueOf(n).toCharArray();

        int i = arr.length - 2;

        // Step 1: Find pivot
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        if (i < 0) {
            return -1;
        }

        // Step 2: Find next greater digit
        int j = arr.length - 1;

        while (arr[j] <= arr[i]) {
            j--;
        }

        // Swap
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        // Step 3: Reverse remaining digits
        int left = i + 1;
        int right = arr.length - 1;

        while (left < right) {
            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        long ans = Long.parseLong(new String(arr));

        return ans > Integer.MAX_VALUE ? -1 : (int) ans;
    }
}
