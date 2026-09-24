package arrays3;

import java.util.ArrayList;
import java.util.List;

public class ReversePairs {
    static int cnt = 0;
    public static void main(String[] args) {
        int[] arr = {4,1,2,3,1};
        System.out.println(reversePairs(arr));
    }
    static int reversePairs(int[] arr){
        return mergeSortHelper(arr, 0, arr.length-1);
    }
    // Merges two sorted ranges into the original array.
    static void merge(int[] arr, int left, int mid, int right) {
        List<Integer> leftPart = new ArrayList<>();
        List<Integer> rightPart = new ArrayList<>();

        // Copy left range to preserve values during merging.
        for (int index = left; index <= mid; index++) {
            leftPart.add(arr[index]);
        }

        // Copy right range for safe comparison during merging.
        for (int index = mid + 1; index <= right; index++) {
            rightPart.add(arr[index]);
        }

        int leftIndex = 0;
        int rightIndex = 0;
        int writeIndex = left;

        // Compare both ranges until one becomes empty.
        while (leftIndex < leftPart.size() && rightIndex < rightPart.size()) {
            // Take from left on equality to keep sorting stable.
            if (leftPart.get(leftIndex) <= rightPart.get(rightIndex)) {
                arr[writeIndex] = leftPart.get(leftIndex);
                leftIndex++;
            } else {
                arr[writeIndex] = rightPart.get(rightIndex);
                rightIndex++;
            }
            writeIndex++;
        }

        // Copy remaining left values as they are already sorted.
        while (leftIndex < leftPart.size()) {
            arr[writeIndex] = leftPart.get(leftIndex);
            leftIndex++;
            writeIndex++;
        }

        // Copy remaining right values as they are already sorted.
        while (rightIndex < rightPart.size()) {
            arr[writeIndex] = rightPart.get(rightIndex);
            rightIndex++;
            writeIndex++;
        }
    }

    // Divides the range and merges both sorted halves.
    static int mergeSortHelper(int[] arr, int left, int right) {
        int cnt = 0;
        // A range of zero or one value is already sorted.
        if (left >= right) {
            return cnt;
        }

        int mid = left + (right - left) / 2;

        // Sort left half before merging.
        cnt += mergeSortHelper(arr, left, mid);

        // Sort right half before merging.
        cnt += mergeSortHelper(arr, mid + 1, right);
        cnt += countPairs(arr, left, mid, right);
        // Merge both sorted halves.
        merge(arr, left, mid, right);
        return cnt;
    }

    static int countPairs(int[] arr, int left, int mid, int right) {
        int ans = mid + 1;
        int cnt = 0;
        for(int i = left; i <= mid ; i++){
            while(ans <= right && arr[i] > 2*arr[ans]) ans++;
            cnt += (ans - (mid + 1));
        }
        return cnt;
    }


}
