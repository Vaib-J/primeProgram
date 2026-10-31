package testing;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<List<Integer>> ans = generate(30);

    }
    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        generateHelper(numRows, ans);
        return ans;


    }
    public static void generateHelper(int rows, List<List<Integer>> ans){

        for(int i = 1; i <= rows; i++){
            List<Integer> cur = new ArrayList<>();
            int C = 1;
            for(int j = 1; j <= i; j++){
                cur.add(C);
                C = C * (i-j) / j;
                System.out.println(C);
            }
            System.out.println(cur);
            ans.add(cur);
        }
    }
    public int nCr(int n, int r){
        if(r == 0 || n == r) return 1;
        return nCr(n-1, r -1) + nCr(n -1, r);
    }
}
