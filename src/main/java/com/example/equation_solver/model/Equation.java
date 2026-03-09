package com.example.equation_solver.model;

public class Equation {

    private String id;
    private String equation;
    private TreeNode root;

    public Equation(String id,String equation,TreeNode root){
        this.id = id;
        this.equation = equation;
        this.root = root;
    }

    public String getId(){
        return id;
    }

    public String getEquation(){
        return equation;
    }

    public TreeNode getRoot(){
        return root;
    }

}