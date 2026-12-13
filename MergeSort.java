public class MergeSort {
    public static int[] copyRange(int[] arr, int start, int end) {
        int[] result = new int[end - start];

        for(int i = start; i < end; i++) {
            result[i - start] = arr[i];
        }

        return result;
    }

    public static int[] sort(int[] arr) {
        if(arr.length <= 1) return arr;

        int mid = arr.length / 2;
        int[] left = copyRange(arr, 0, mid);
        int[] right = copyRange(arr, mid, arr.length);

        left = sort(left);
        right = sort(right);

        return merge(left, right);
    }

    public static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while(i < left.length && j < right.length) {
            if(left[i] <= right[j]) {
                result[k] = left[i];
                i++;
            }
            else {
                result[k] = right[j];
                j++;
            }
            k++;
        }
        
        while(i < left.length) {
            result[k] = left[i];
            i++;
            k++;
        }
        while(j < right.length) {
            result[k] = right[j];
            j++;
            k++;
        }

        return result;
    }
}