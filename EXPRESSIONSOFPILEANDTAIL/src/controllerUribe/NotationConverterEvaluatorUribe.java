package controllerUribe;

import java.util.HashMap;
import java.util.Map;
import modelUribe.StackListUribe;

public class NotationConverterEvaluatorUribe {

    private StringBuilder steps; // Guarda los pasos del proceso

    public NotationConverterEvaluatorUribe() {
        steps = new StringBuilder();
    }

    public String getSteps() {
        return steps.toString();
    }
    public boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }
    public int precedenceInExpression(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
        }
        return 0;
    }
    public int precedenceInStack(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
            case '(': return 0;
        }
        return 0;
    }
    public String convertToPostfix(String infix) {
        StringBuilder postfix = new StringBuilder();
        StackListUribe<Character> stack = new StackListUribe<>();

        for (char c : infix.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                postfix.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(')
                    postfix.append(stack.pop());
                stack.pop();
            } else if (isOperator(c)) {
                while (!stack.isEmpty() &&
                       precedenceInStack(stack.peek()) >= precedenceInExpression(c))
                    postfix.append(stack.pop());
                stack.push(c);
            }
        }
        while (!stack.isEmpty())
            postfix.append(stack.pop());

        return postfix.toString();
    }

    public double operate(double a, char op, double b) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return a / b;
            case '^': return Math.pow(a, b);
        }
        return 0;
    }

    public double evaluatePostfixStepByStep(String postfix, Map<Character, Double> values) {
        StackListUribe<Double> stack = new StackListUribe<>();
        steps.setLength(0); // Limpia los pasos anteriores
        steps.append("Evaluating postfix: ").append(postfix).append("\n\n");

        for (char c : postfix.toCharArray()) {
            if (Character.isDigit(c)) {
                stack.push((double) (c - '0'));
                steps.append("Push ").append(c).append("\n");
            } else if (Character.isLetter(c)) {
                Double val = values.get(c);
                if (val != null) {
                    stack.push(val);
                    steps.append("Push ").append(c).append(" = ").append(val).append("\n");
                }
            } else if (isOperator(c)) {
                double b = stack.pop();
                double a = stack.pop();
                double result = operate(a, c, b);
                stack.push(result);
                steps.append("Operate: ").append(a).append(" ").append(c).append(" ").append(b)
                     .append(" = ").append(result).append("\n");
            }
        }
        double finalResult = stack.pop();
        steps.append("\nFinal Result = ").append(finalResult).append("\n");
        return finalResult;
    }
}
