package binarySearch2;

public class BookAllocationProblem {
    public static void main(String[] args) {
        int[] nums = {12,34,67,90};
        int m = 2;
        System.out.println(findPages(nums, m));
    }

    static int findPages(int[] nums, int m){
        int n = nums.length;
        if(m > n) return -1;
        int low = Integer.MIN_VALUE;
        int high = 0;
        for(int i = 0; i < n; i++){
            high += nums[i];
            low = Math.max(low, nums[i]);
        }

        while(low <= high){
            int mid = low + (high - low) / 2;
            int students = countStudents(nums, mid);
            if(students > m) low = mid +1;
            else high = mid - 1;
        }
        return low;
    }
    static int  countStudents(int[] nums, int pages){
        int students = 1;
        long pagesStudent = 0;
        for(int i = 0; i < nums.length; i++){
            if(pagesStudent + nums[i] <= pages){
                pagesStudent += nums[i];
            } else {
                students += 1;
                pagesStudent = nums[i];
            }
        }
        return students;
    }
}
