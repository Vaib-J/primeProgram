package arrays2;

public class RearrangeArrayElementsBySign {
    public static void main(String[] args) {
        int a[] = {3,1,-2,-5,2,-4};
        solution(a);
    }
    static void solution(int[] nums){
        int pos = 0;
        int neg = 1;
        int ans[] = new int[nums.length];
        for(int i =0; i < nums.length; i++){
            if(nums[i] > 0) {
                ans[pos] = nums[i];
                if(pos + 2 < nums.length) {
                    pos += 2;
                }
            } else {
                ans[neg] = nums[i];
                if(neg + 2 < nums.length){
                    neg += 2;
                }
            }
        }
    }
}
