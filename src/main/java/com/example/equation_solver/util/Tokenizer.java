package com.example.equation_solver.util;

import java.util.*;

public class Tokenizer {

    public static List<String> tokenize(String expression){

        expression = expression.replaceAll("\\s+","");

        List<String> tokens = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        for(int i=0;i<expression.length();i++){

            char c = expression.charAt(i);

            if(Character.isDigit(c)){
                current.append(c);
            }

            else if(Character.isLetter(c)){

                if(current.length()>0){
                    tokens.add(current.toString());
                    tokens.add("*");
                    current.setLength(0);
                }

                tokens.add(String.valueOf(c));
            }

            else{

                if(current.length()>0){
                    tokens.add(current.toString());
                    if(c == '('){
                        tokens.add("*");
                    }
                    current.setLength(0);
                }

                tokens.add(String.valueOf(c));
            }
        }

        if(current.length()>0){
            tokens.add(current.toString());
        }

        return tokens;
    }
}