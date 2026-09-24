package arrays3;

import java.util.ArrayList;
import java.util.List;

public class CountInversions {
    public static void main(String[] args) {
        int[] arr = {5,3,2,1,4};
        int ans = numberOfInversions(arr, arr.length);
        System.out.println(ans);
    }

    // Merges two sorted ranges into the original array.
    private static int merge(int[] arr, int left, int mid, int right) {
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
        int cnt = 0;
        // Compare both ranges until one becomes empty.
        while (leftIndex < leftPart.size() && rightIndex < rightPart.size()) {
            // Take from left on equality to keep sorting stable.
            if (leftPart.get(leftIndex) <= rightPart.get(rightIndex)) {
                arr[writeIndex] = leftPart.get(leftIndex);
                leftIndex++;
            }
            // right is smaller
            else {
                arr[writeIndex] = rightPart.get(rightIndex);
                cnt += leftPart.size() - leftIndex;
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
        return cnt;
    }

    // Divides the range and merges both sorted halves.
    private static int mergeSortHelper(int[] arr, int left, int right) {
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

        // Merge both sorted halves.
        cnt += merge(arr, left, mid, right);
        return cnt;
    }

    // Sorts the array using merge sort.

    static int numberOfInversions(int[] nums, int n ){
        return mergeSortHelper(nums, 0, n -1);
    }


}
