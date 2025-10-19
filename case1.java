import java.util.Scanner;
import java.util.Stack;

public class case1 {

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    static int precedence(char c) {
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }

    static boolean isValidInfix(String expr) {
        expr = expr.replaceAll("\\s+", "");
        char[] arr = expr.toCharArray();
        boolean lastWasOperator = true;
        for (char c : arr) {
            if (Character.isDigit(c)) {
                lastWasOperator = false;
            } else if (isOperator(c)) {
                if (lastWasOperator) return false;
                lastWasOperator = true;
            } else if (c == '(' || c == ')') {
            } else {
                return false;
            }
        }
        return !lastWasOperator;
    }

    static String infixToPostfix(String expr) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for (char c : expr.toCharArray()) {
            if (Character.isDigit(c)) {
                result.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop());
                }
                stack.pop();
            } else if (isOperator(c)) {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) {
                    result.append(stack.pop());
                }
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    static String infixToPrefix(String expr) {
        StringBuilder reversed = new StringBuilder(expr).reverse();
        for (int i = 0; i < reversed.length(); i++) {
            if (reversed.charAt(i) == '(')
                reversed.setCharAt(i, ')');
            else if (reversed.charAt(i) == ')')
                reversed.setCharAt(i, '(');
        }
        String postfix = infixToPostfix(reversed.toString());
        return new StringBuilder(postfix).reverse().toString();
    }

    static double evaluatePostfix(String expr) {
        Stack<Double> stack = new Stack<>();
        for (char c : expr.toCharArray()) {
            if (Character.isDigit(c)) {
                stack.push((double) (c - '0'));
            } else if (isOperator(c)) {
                double b = stack.pop();
                double a = stack.pop();
                switch (c) {
                    case '+' -> stack.push(a + b);
                    case '-' -> stack.push(a - b);
                    case '*' -> stack.push(a * b);
                    case '/' -> stack.push(a / b);
                    case '^' -> stack.push(Math.pow(a, b));
                }
            }
        }
        return stack.pop();
    }

    static double evaluatePrefix(String expr) {
        Stack<Double> stack = new Stack<>();
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);
            if (Character.isDigit(c)) {
                stack.push((double) (c - '0'));
            } else if (isOperator(c)) {
                double a = stack.pop();
                double b = stack.pop();
                switch (c) {
                    case '+' -> stack.push(a + b);
                    case '-' -> stack.push(a - b);
                    case '*' -> stack.push(a * b);
                    case '/' -> stack.push(a / b);
                    case '^' -> stack.push(Math.pow(a, b));
                }
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan notasi infix: ");
        String infix = sc.nextLine().replaceAll("\\s+", "");

        if (!isValidInfix(infix)) {
            System.out.println("Notasi infix tidak valid");
            return;
        }

        String postfix = infixToPostfix(infix);
        String prefix = infixToPrefix(infix);
        double hasilPostfix = evaluatePostfix(postfix);
        double hasilPrefix = evaluatePrefix(prefix);

        System.out.println("Infix  : " + infix);
        System.out.println("Postfix: " + postfix);
        System.out.println("Prefix : " + prefix);
        System.out.println("Hasil Postfix: " + hasilPostfix);
        System.out.println("Hasil Prefix : " + hasilPrefix);
    }
}
