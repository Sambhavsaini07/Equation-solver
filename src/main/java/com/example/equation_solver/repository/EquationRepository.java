package com.example.equation_solver.repository;

import com.example.equation_solver.model.Equation;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class EquationRepository {

    private Map<String, Equation> storage = new HashMap<>();

    public void save(Equation equation){
        storage.put(equation.getId(),equation);
    }

    public Equation findById(String id){
        return storage.get(id);
    }

    public List<Equation> findAll(){
        return new ArrayList<>(storage.values());
    }

}
