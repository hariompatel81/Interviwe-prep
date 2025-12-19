public class LargestInArray {
    public int findLargest(int[] arr, int index, int largest) {
        if (index == arr.length) {
            return largest;
        }
        if (arr[index] > largest) {
            largest = arr[index];
        }
        return findLargest(arr, index + 1, largest);
    }

    public static void main(String args[]) {
        int[] array = {3, 5, 7, 2, 8, -1, 4};
        LargestInArray lia = new LargestInArray();
        int largest = lia.findLargest(array, 0, Integer.MIN_VALUE);
        System.out.println("The largest element in the array is: " + largest);
    }
}
