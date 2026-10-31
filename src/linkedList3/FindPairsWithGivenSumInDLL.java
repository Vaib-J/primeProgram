package linkedList3;

import java.util.ArrayList;
import java.util.List;

public class FindPairsWithGivenSumInDLL {
    public List<List<Integer>> findPairsWithGivenSum(ListNode head, int target) {
        // Your code goes here
        List<List<Integer>> ans = new ArrayList<>();

        ListNode left = head;
        ListNode right = head;
        while(right.next != null){
            right =  right.next;
        }

        while(left.val < right.val){
            int sum = left.val + right.val;
            if(sum == target) {
                ans.add(new ArrayList<>(List.of(left.val, right.val)));
            }
            if(sum < target) {
                left = left.next;
            } else if(sum > target) {
                right = right.prev;
            } else{
                left = left.next;
                right = right.prev;
            }
        }
        return ans;
    }
}
