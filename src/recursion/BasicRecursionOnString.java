package recursion;

public class BasicRecursionOnString {
    public static void main(String[] args) {
        System.out.println(reverse("Vaibhav"));
        System.out.println(palindrome("vaibhav", 0, 6));
        System.out.println(palindrome("aba", 0, 2));
        System.out.println(removeChar("banana", 'a', 0));
        System.out.println(areEqual("abs", "abs", 0));
        System.out.println(vowels("abioue", 0));
    }
    static String reverse(String str){
        if(str.length() <= 1){
            return str;
        }

        return reverse(str.substring(1)) + str.charAt(0);
    }
    static boolean palindrome(String s, int l, int r){
        if(l > r) return true;

        if(s.charAt(l) != s.charAt(r)) return false;

        return palindrome(s, ++l, --r);
    }
    static String removeChar(String s, char target, int index){
        if(index == s.length()){
            return "";
        }

        String remaining = removeChar(s, target, index + 1);
        if(s.charAt(index) == target){
            return remaining;
        }

        return s.charAt(index) + remaining;
    }

    static boolean areEqual(String str1, String str2, int index){
        if(str1.length() != str2.length()) return false;

        if(index == str1.length()) return true;

        if(str1.charAt(index) != str2.charAt(index)) return false;

        return areEqual(str1, str2, index + 1);
    }

    static void removeChar(String s, char target, int index, StringBuilder result){
        if(index == s.length()) return;
        if(s.charAt(index) != target) result.append(s.charAt(index));
        removeChar(s, target, index + 1, result);
    }

    static int vowels(String s, int index){
        if(index == s.length()) return 0;
        char ch = Character.toLowerCase(s.charAt(index));

        int count = 0;

        if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
            count = 1;
        }
        return count + vowels(s,index+1);
    }

    static int countChar(String s, char target, int index){
        if(index == s.length()) return  0;

        int count = 0;
        if(s.charAt(index) == target) count=1;
        return count + countChar(s, target, index  + 1);
    }
    static void removeSpace(String s, int index, StringBuilder result){
        if(index == s.length()) return;

        char ch = s.charAt(index);
        if(!Character.isWhitespace(ch)){
            result.append(ch);
        }
        removeSpace(s, index + 1, result);
    }
}
