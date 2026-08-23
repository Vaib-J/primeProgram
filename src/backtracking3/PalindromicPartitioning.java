package backtracking3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PalindromicPartitioning {
    public static void main(String[] args) {
        String s = "abbaca";
        List<List<String>> ans = palindromicPartition(s);
        for(List<String> ss: ans){
            for(String x : ss){
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }
    static List<List<String>> palindromicPartition(String s){
        List<List<String>> ans = new ArrayList<>();
        palindromicHelper(s,ans, 0, new ArrayList<>());
       return ans;
    }

    static boolean isPalindrome(String s, int l, int r) {
        while(l <= r){
            if(s.charAt(l) != s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return  true;
    }
    static void palindromicHelper(String s, List<List<String>> ans, int index, List<String> cur){
        if(index == s.length()){
            List<String> copyCur = new ArrayList<>(cur);
            ans.add(copyCur);
            return;
        }

        for(int i = index; i < s.length(); i++){
            if(isPalindrome(s, index, i)){
                cur.add(s.substring(index, i+1));
                palindromicHelper(s, ans, i+1, cur);
                cur.removeLast();
            }
        }
    }
}
