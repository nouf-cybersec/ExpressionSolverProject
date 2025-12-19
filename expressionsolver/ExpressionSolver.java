package expressionsolver;

import java.util.Scanner;
import java.util.Stack;

public class ExpressionSolver {
    
    public static String solver(String exp) {
        exp = exp.replaceAll("\\s+", "");
        try {
            Stack<Integer> numbers = new Stack<>();
            Stack<Character> operators = new Stack<>();
            for (int i = 0; i < exp.length(); i++) {
                char c = exp.charAt(i);
                if (Character.isDigit(c)) {
                    int num = 0;
                    while (i < exp.length() && Character.isDigit(exp.charAt(i))) {
                        num = num * 10 + (exp.charAt(i) - '0');
                        i++;
                    }
                    i--; 
                    numbers.push(num);
                } else if (c == '(') {
                    operators.push(c);
                } else if (c == ')') {
                    while (!operators.isEmpty() && operators.peek() != '(') {
                        numbers.push(applyOperation(operators.pop(), numbers.pop(), numbers.pop()));
                    }
                    operators.pop();
                } else if (isOperator(c)) {
                    while (!operators.isEmpty() && precedence(operators.peek()) >= precedence(c)) {
                        numbers.push(applyOperation(operators.pop(), numbers.pop(), numbers.pop()));
                    }
                    operators.push(c);
                }
            }

            while (!operators.isEmpty()) {
                numbers.push(applyOperation(operators.pop(), numbers.pop(), numbers.pop()));
            }

            return String.valueOf(numbers.pop());
        } catch (Exception e) {
            return "Invalid Expression";
        }
    }

    private static int precedence(char op) {
        if (op == '+' || op == '-') {
            return 1;
        }
        if (op == '*' || op == '/') {
            return 2;
        }
        if (op == '^') {
            return 3;
        }
        return 0;
    }

    private static int applyOperation(char op, int b, int a) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            case '^':
                return (int) Math.pow(a, b);
        }
        return 0;
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Please enter an algebric expression:");
        String input = s.nextLine();

        String output = (String) solver(input);
        System.out.println("The result of this expression = " + output);

    }
}
