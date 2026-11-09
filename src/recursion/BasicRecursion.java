package recursion;

public class BasicRecursion {
    public static void main(String[] args) {
//        printName(0);
//        printLinearly(10, 1);
//        printLinearlyNto1(5);
//        print1toN(3);
//        printNto1(3);
//        System.out.println(sumOfN(5));
//        System.out.println(factorial(5));
//        System.out.println(fibonacci(4));
        int[] arr = {1,5,2,3,4,5};
//        reverseArray(arr, 0, arr.length-1);
//        System.out.println(arr[0]);
//        System.out.println(arr[1]);
//        System.out.println(arr[2]);System.out.println(arr[3]);
//        System.out.println(stringPalindrome("aba", 0));
//        System.out.println(sumOfArray(arr, 0));
//        System.out.println(findMax(arr, 0));
//        System.out.println(findMin(arr, 0));
        System.out.println(lastOccurrence(arr, 5, 0));

    }

    static void printName(int n){
        if(n == 5) return;
        System.out.println("Vaibhav");
        printName(++n);
    }
    static void printLinearly(int n, int x){
        if(x > n){
            return;
        }
        System.out.println(x);
        printLinearly(n, x + 1);
    }
    static void printLinearlyNto1(int n){
        if(n < 1) return;
        System.out.println(n);
        printLinearlyNto1(--n);
    }
    static void print1ToN(int n) {

        // Base case
        if (n == 0) {
            return;
        }

        // Recursive call
        print1ToN(n - 1);

        // Work during returning
        System.out.print(n + " ");
    }
    static void printNTo1(int n) {

        // Base case
        if (n == 0) {
            return;
        }

        // Work during calling
        System.out.print(n + " ");

        // Recursive call
        printNTo1(n - 1);
    }
    static int sumOfN(int n){
        if(n == 0) return 0;
        return  n + sumOfN(n - 1);
    }

    static int factorial(int n){
        if(n <= 1) return 1;
        return n * factorial(n-1);
    }
    static int fibonacci(int n){
        if(n == 0) return 0;
        if(n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n -2);
    }

    static void reverseArray(int[] arr, int first, int last){
        if(first >= last){
            return;
        }
        int temp = arr[first];
        arr[first] = arr[last];
        arr[last] = temp;
        reverseArray(arr, ++first, --last);
    }

    static boolean stringPalindrome(String str, int index){
        if(index >= (str.length()/2)){
            return true;
        }
        if(str.charAt(str.length() - index - 1) != str.charAt(index)){
            return false;
        }
        return stringPalindrome(str, index + 1);
    }

    static int sumOfArray(int[] arr, int index){
        if(index == arr.length){
            return 0;
        }
        return arr[index] + sumOfArray(arr, index + 1);
    }
    static int findMax(int[] arr, int index){
        if(index == arr.length - 1){
            return arr[index];
        }
        int max = findMax(arr, index + 1);
        return Math.max(max, arr[index]);
    }
    static int findMin(int[] arr, int index){
        if(index == arr.length - 1){
            return arr[index];
        }
        int max = findMin(arr, index + 1);
        return Math.min(max, arr[index]);
    }

    static int lastOccurrence(int[] arr, int target, int index){
        if(index == arr.length) return -1;
        int ans = lastOccurrence(arr, target, index + 1);
        if(ans != -1){
            return ans;
        }
        if(arr[index] == target){
            return index;
        }
        return -1;
    }
}
