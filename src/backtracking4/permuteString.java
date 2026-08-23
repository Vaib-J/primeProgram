package backtracking4;

import java.util.ArrayList;
import java.util.List;

public class permuteString {
    public static void main(String[] args) {
        String s = "ABC";
        List<String> a  = permuteStr(s);
        System.out.println(a);

    }
    static List<String> permuteStr(String str) {
        List<String> ans = new ArrayList<>();
        permuteHelper(str, 0, str.length() - 1, ans);
        return ans;
    }

    private static void permuteHelper(String str, int l, int r, List<String> ans) {
        if(l == r){
            ans.add(str);
            return;
        }

        for(int i = l; i <= r; i++){
            str = swap(str, i, l);
            permuteHelper(str, l + 1, r, ans);
            str = swap(str, i, l);

        }
    }
    static String swap(String str, int a, int b){
        char[] s = str.toCharArray();
        char temp = s[a];
        s[a] = s[b];
        s[b] = temp;
        str = new String(s);
        return str;
    }
}
