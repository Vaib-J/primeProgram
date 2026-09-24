package arrays3;

import java.util.Arrays;


public class mergeTwoSortedArray {
    public static void main(String[] args) {
        int nums1[] = {1,2,3,4,5};
        int nums2[] = {3,4,5,6,7};
        merge(nums1, nums2, nums1.length, nums2.length);
        for(int x : nums1){
            System.out.print(x + " ");
        }
        System.out.println();
        for(int x : nums2){
            System.out.print(x + " ");
        }
        System.out.println();

        int arr1[] = {3,4,6,7,8,9};
        int arr2[] = {3,4,5,6,7};
        mergeOptimal2(arr1, arr2, arr1.length, arr2.length);
        for(int x : arr1){
            System.out.print(x + " ");
        }
        System.out.println();
        for(int x : arr2){
            System.out.print(x + " ");
        }
        System.out.println();
    }

    static void merge(int arr1[], int arr2[], int n, int m ){

        int[] arr3 = new int[n+m];

        int left = 0;
        int right = 0;
        int index = 0;

        while(left < n && right < m){
            if (arr1[left] <= arr2[right]) {
                arr3[index] = arr1[left];
                left ++; index ++;
            }
            else{
                arr3[index] = arr1[right];
                right ++; index ++;
            }
        }
        while(left < n){
            arr3[index] = arr1[left++];
        }
        while(right < n){
            arr3[index] = arr1[right++];
        }
//        for(int i = 0; i < n+m; i++){
//            if(i<n) arr1[i] = arr3[i];
//            else arr2[i - n] = arr3[i];
//        }
    }

    static void mergeOptimal(int arr1[] , int [] arr2, int n, int m ){
        int left = n -1;
        int right = 0;

        while(left >= 0 && right < m){
            if(arr1[left] > arr2[right]){
                int temp  = arr1[left];
                arr1[left] = arr2[right];
                arr2[right] = temp;
                left--; right++;
            }
            else{
                break;
            }
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
    }

    static void mergeOptimal2(int nums1[], int nums2[], int n, int m){
        int len = (n+m);
        int gap = (len / 2) + (len % 2);

        while(gap > 0){
            int left = 0;
            int right = left + gap;
            while(right < len){
                if(left < n && right >= n){
                    swapIfGrater(nums1, nums2, left, right - n);
                }
                // arr2 and arr2
                else if (left >= n) {
                    swapIfGrater(nums2, nums2, left - n, right - n);
                } // arr1 and arr2
                else {
                    swapIfGrater(nums1, nums1, left, right);
                }
                left++; right++;
            }
            if(gap == 1) break;
            gap = (gap / 2)+(gap %2);
        }
    }
    static void swapIfGrater(int arr1[], int arr2[], int ind1, int ind2){
        if(arr1[ind1] > arr2[ind2]){
            int temp  = arr1[ind1];
            arr1[ind1] = arr2[ind2];
            arr2[ind2] = temp;
        }
    }
}
