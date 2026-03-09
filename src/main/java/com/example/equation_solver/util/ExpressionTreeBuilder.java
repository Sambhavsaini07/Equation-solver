package com.example.equation_solver.util;

import com.example.equation_solver.model.TreeNode;

import java.util.*;

public class ExpressionTreeBuilder {

    public static TreeNode buildTree(List<String> postfix){

        Stack<TreeNode> stack = new Stack<>();

        for(String token : postfix){

            if(token.matches("[a-zA-Z0-9]+")){
                stack.push(new TreeNode(token));
            }

            else{

                TreeNode right = stack.pop();
                TreeNode left = stack.pop();

                TreeNode node = new TreeNode(token);

                node.left = left;
                node.right = right;

                stack.push(node);
            }

        }

        return stack.pop();
    }

}