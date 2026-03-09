package com.example.equation_solver.service;

import com.example.equation_solver.model.TreeNode;
import java.util.Map;

public class ExpressionEvaluator {

    public static double evaluate(TreeNode node,
                                  Map<String, Double> variables) {

        // Leaf node
        if (node.left == null && node.right == null) {

            if (variables.containsKey(node.value)) {
                return variables.get(node.value);
            }

            try {
                return Double.parseDouble(node.value);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Missing variable value: " + node.value);
            }
        }

        double left = evaluate(node.left, variables);
        double right = evaluate(node.right, variables);

        switch (node.value) {

            case "+":
                return left + right;

            case "-":
                return left - right;

            case "*":
                return left * right;

            case "/":
                if (right == 0)
                    throw new ArithmeticException("Division by zero");
                return left / right;

            case "^":
                return Math.pow(left, right);
        }

        throw new RuntimeException("Invalid operator: " + node.value);
    }
}