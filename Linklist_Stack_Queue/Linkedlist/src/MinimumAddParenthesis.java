import java.util.Stack;

public class MinimumAddParenthesis {
    public static void main(String[] args) {
        String s = "))())(";
        System.out.println(minimumInsertions(s));
    }

    public static int minAddToMakeValid(String str) {
        Stack<Character> stack = new Stack<>();
        for (char ch : str.toCharArray()) {
            if (ch == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop(); // matched pair
            } else {
                stack.push(ch); // unmatched parenthesis
            }
        }
        return stack.size(); // remaining unmatched parentheses
    }

    public static int minimumInsertions(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = s.length() - 1; i > 0; i--) {
            if (s.charAt(i) == '(' && !stack.isEmpty()) {
                char top = stack.pop();
                if (top == stack.peek() && !stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(s.charAt(i));
            }
        }
        return stack.size();
    }
}
