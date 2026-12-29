import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Valid Parentheses (LeetCode 20)
 *
 * Problem: Given a string containing only '(', ')', '{', '}', '[' and ']',
 * return true if every opening bracket is closed by the same type of
 * bracket and in the correct order.
 *
 * Approach (Stack):
 *   - Push every opening bracket onto the stack.
 *   - When a closing bracket arrives, the top of the stack must be its
 *     matching opening bracket. If the stack is empty or the top does not
 *     match, the string is invalid.
 *   - At the end, the string is valid only if the stack is empty
 *     (no unclosed opening brackets left).
 *
 * Why a stack? The most recently opened bracket must be closed first,
 * which is exactly last-in, first-out order.
 *
 * Time:  O(n) - one pass over the string.
 * Space: O(n) - in the worst case (all opening brackets) the stack holds n.
 */
public class ValidParentheses {

    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                // Closing bracket with nothing to match -> invalid.
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                boolean matches = (top == '(' && c == ')')
                        || (top == '{' && c == '}')
                        || (top == '[' && c == ']');
                if (!matches) {
                    return false;
                }
            }
        }

        // Valid only if every opening bracket was closed.
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()"));       // true
        System.out.println(isValid("()[]{}"));   // true
        System.out.println(isValid("(]"));       // false
        System.out.println(isValid("([)]"));     // false
        System.out.println(isValid("{[]}"));     // true
        System.out.println(isValid("("));        // false
    }
}
