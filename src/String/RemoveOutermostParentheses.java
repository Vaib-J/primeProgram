package String;

public class RemoveOutermostParentheses {
    public static void main(String[] args) {
        String s= "(()())(())";
        System.out.println(removeOuterParentheses(s));
        System.out.println(removeOuterParentheses("()(()())(())"));
    }
    static String removeOuterParentheses(String s) {
        StringBuilder sb = new StringBuilder();
        int open = 0, close = 0;
        for(char c : s.toCharArray()){
            if('(' == c){
                open++;
                if(open != close && open != 1) {
                    sb.append(c);
                } else if (open == close) {
                    open = 0;
                    close = 0;
                }
            } else if (')' == c) {
                close++;
                if(open != close) {
                    sb.append(c);
                } else if (open == close) {
                    close = 0;
                    open = 0;
                }
            }
        }
        return sb.toString();
    }
}
