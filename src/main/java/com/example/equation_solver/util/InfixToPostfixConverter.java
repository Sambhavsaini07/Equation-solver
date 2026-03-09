package com.example.equation_solver.util;

import java.util.*;

public class InfixToPostfixConverter {

    private static int precedence(String op){

        switch(op){
            case "+":
            case "-":
                return 1;

            case "*":
            case "/":
                return 2;

            case "^":
                return 3;
        }

        return -1;
    }

    public static List<String> convert(List<String> tokens){

        Stack<String> stack = new Stack<>();
        List<String> output = new ArrayList<>();

        for(String token : tokens){

            // operand
            if(token.matches("[a-zA-Z0-9]+")){
                output.add(token);
            }

            // left parenthesis
            else if(token.equals("(")){
                stack.push(token);
            }

            // right parenthesis
            else if(token.equals(")")){

                while(!stack.isEmpty() && !stack.peek().equals("(")){
                    output.add(stack.pop());
                }

                if(!stack.isEmpty()){
                    stack.pop(); // remove "("
                }
            }

            // operator
            else{

                while(!stack.isEmpty() &&
                      !stack.peek().equals("(") &&
                      precedence(stack.peek()) >= precedence(token)){

                    output.add(stack.pop());
                }

                stack.push(token);
            }
        }

        while(!stack.isEmpty()){
            output.add(stack.pop());
        }

        return output;
    }
}