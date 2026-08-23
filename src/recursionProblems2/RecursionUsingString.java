package recursionProblems2;

public class RecursionUsingString {
    public static void main(String[] args) {
        String s = "abc";
//        System.out.println(isPalindrome(s));
//        String s1 = "aaaa";
//        String ss = "aa";
//        System.out.println(countOccurrence(ss,s1));
        printAllSubsets(s);
        char a = 'a';
        System.out.println();
    }

    static boolean isPalindrome(String s) {
        return isPalindromeHelper(s, 0, s.length()- 1);
    }

    static boolean isPalindromeHelper(String s, int l, int r) {
        if(l >= r) return true;
        if(s.charAt(l) == s.charAt(r)){
            return isPalindromeHelper(s, l+ 1, r - 1);
        } else return false;
    }

    static int countOccurrence(String t, String s){
        return countOccurrencesHelper(t,s,0);
    }

//    static int countOccurrencesHelper(String t, String s, int index){
//        if(index > t.length() - s.length()) return 0;
//        if(t.substring(index, index + s.length()).equals(s)) {
//            return 1 + countOccurrenceHelper(t,s,index+1);
//        } return countOccurrenceHelper(t,s,index+1);
//    }
    static int countOccurrencesHelper(String t, String s, int i) {
        if (i > s.length() - t.length()) {
            return 0;
        }
        int subProblemKaAnswer = countOccurrencesHelper(t, s, i + 1);

        boolean doStartingCharsMatch = s.substring(i, i + t.length()).equals(t);

        if (doStartingCharsMatch) return subProblemKaAnswer + 1;
        else return subProblemKaAnswer;
    }

    static void printAllSubsets(String s){
        printAllSubsetsHelper(s, 0, "");
    }
    static void printAllSubsetsHelper(String s, int i, String cur){
        if(s.length() == i) {
            System.out.println(cur);
            return;
        }
        printAllSubsetsHelper(s, i+1, cur+s.charAt(i));
        printAllSubsetsHelper(s,i+1, cur);
    }
}
