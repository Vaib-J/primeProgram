package recursionProblems2;
import java.util.*;
public class Solution {
    static List<String> list = new ArrayList<String>();
    public static void main(String[] args) {
        List<String> list = findSubstrings("abcd");
        System.out.println(list);
    }
    public static List<String> findSubstrings(String s) {
        //You can code here
        printAllSubsetsHelper(s, 0, "");
        System.out.println(list);
        list.sort(null);
        System.out.println(list);
        return list;
    }
    static void printAllSubsetsHelper(String s, int i, String cur){
        if(s.length() == i) {
            if(cur.isEmpty()) return;

            list.add(cur);
            return;
        }
        printAllSubsetsHelper(s, i+1, cur+s.charAt(i));
        printAllSubsetsHelper(s,i+1, cur);
    }
}
