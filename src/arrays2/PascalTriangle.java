package arrays2;

import java.util.ArrayList;

public class PascalTriangle {
    public static void main(String[] args) {
        System.out.println(pascalTriangle(30));
    }

    static int funcNcR(int n, int r){
        int res = 1;

        for(int i =0; i < r; i++){
            res = res * (n-i);
            res = res / (i + 1);
        }
        return res;
    }

    static ArrayList<Integer> generateRow(int row){
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        int ans = 1;
        for(int col = 1; col < row; col++){
            ans = ans * (row-col);
            ans = ans / (col);
            arr.add(ans);
        }
        return arr;
    }

    static ArrayList<ArrayList<Integer>> pascalTriangle(int N){
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i = 1; i <= N; i++){
            ans.add(generateRow(i));
        }
        return ans;
    }
}
