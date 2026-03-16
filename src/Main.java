import java.util.*;

interface PalindromeStrategy {
    boolean check(String word);
}

class StackStrategy implements PalindromeStrategy {

    public boolean check(String word) {

        Stack<Character> stack = new Stack<>();

        for(int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        String reversed = "";

        while(!stack.isEmpty()) {
            reversed += stack.pop();
        }

        return word.equals(reversed);
    }
}

class DequeStrategy implements PalindromeStrategy {

    public boolean check(String word) {

        Deque<Character> deque = new LinkedList<>();

        for(int i = 0; i < word.length(); i++) {
            deque.add(word.charAt(i));
        }

        while(deque.size() > 1) {
            if(deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }

        return true;
    }
}

class PalindromeService {

    private PalindromeStrategy strategy;

    PalindromeService(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    boolean checkPalindrome(String word) {
        return strategy.check(word);
    }
}

public class Main {

    public static void main(String[] args) {

        String word = "madam";

        PalindromeService service = new PalindromeService(new StackStrategy());

        if(service.checkPalindrome(word)) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }
}