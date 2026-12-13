public class BinarySearch {
    public int search(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(key == arr[mid]) {
                return mid;
            }
            else if(key > arr[mid]) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return -1;
    }
}