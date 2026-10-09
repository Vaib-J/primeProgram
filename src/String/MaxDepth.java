package String;

public class MaxDepth {
    public static void main(String[] args) {
        System.out.println(maxDepth("(1+(2*3)+((8)/4))+1"));
    }

    static int maxDepth(String s) {
        int max = 0;
        int open=0, close =0;
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '(') open++;
            else if (c == ')'){
                max = Math.max(open, max);
                open--;
            }
        }
        return max;
    }
}
