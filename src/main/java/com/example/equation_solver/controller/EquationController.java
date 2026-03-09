package com.example.equation_solver.controller;

import com.example.equation_solver.service.EquationService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/equations")
public class EquationController {

    private EquationService service;

    public EquationController(EquationService service){
        this.service = service;
    }

    @PostMapping("/store")
    public Map<String,String> store(@RequestBody Map<String,String> body){

        String eq = body.get("equation");

        String id = service.storeEquation(eq);

        return Map.of(
                "message","Equation stored successfully",
                "equationId",id
        );
    }

    @GetMapping
    public List<?> getAll(){
        return service.getAll();
    }

    @PostMapping("/{id}/evaluate")
    public Map<String,Object> evaluate(
            @PathVariable String id,
            @RequestBody Map<String,Map<String,Double>> body){

        Map<String,Double> vars = body.get("variables");

        double result = service.evaluate(id,vars);

        return Map.of(
                "equationId",id,
                "variables",vars,
                "result",result
        );
    }

}