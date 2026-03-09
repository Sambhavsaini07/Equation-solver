package com.example.equation_solver.service;

import com.example.equation_solver.model.*;
import com.example.equation_solver.repository.EquationRepository;
import com.example.equation_solver.util.*;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EquationService {

    private EquationRepository repository;
    private int counter = 1;

    public EquationService(EquationRepository repository){
        this.repository = repository;
    }

    public String storeEquation(String eq){

        // validation
        if(eq == null || eq.trim().isEmpty()){
            throw new IllegalArgumentException("Equation cannot be empty");
        }

        try{

            List<String> tokens = Tokenizer.tokenize(eq);

            List<String> postfix =
                    InfixToPostfixConverter.convert(tokens);

            TreeNode root =
                    ExpressionTreeBuilder.buildTree(postfix);

            String id = String.valueOf(counter++);

            Equation equation = new Equation(id,eq,root);

            repository.save(equation);

            return id;

        }catch(Exception e){
            throw new RuntimeException("Invalid equation syntax");
        }
    }

    public List<Equation> getAll(){
        return repository.findAll();
    }

    public double evaluate(String id, Map<String,Double> vars){

        Equation equation = repository.findById(id);

        if(equation == null){
            throw new RuntimeException("Equation not found with id: " + id);
        }

        if(vars == null || vars.isEmpty()){
            throw new RuntimeException("Variable values are required");
        }

        try{
            return ExpressionEvaluator.evaluate(
                    equation.getRoot(),
                    vars
            );
        }catch(Exception e){
            throw new RuntimeException("Error while evaluating equation");
        }
    }
}