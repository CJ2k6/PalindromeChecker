public class Main {

    public static void main(String[] args) {

        String word = "A man a plan a canal Panama";

        String cleaned = word.replaceAll("\\s+", "").toLowerCase();

        int start = 0;
        int end = cleaned.length() - 1;

        boolean isPalindrome = true;

        while(start < end) {
            if(cleaned.charAt(start) != cleaned.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if(isPalindrome) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }
}