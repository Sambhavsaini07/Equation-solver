# Equation Solver API

## Overview
This Spring Boot application stores algebraic equations and evaluates them using variable inputs.

The system converts infix expressions to postfix notation and builds an expression tree for evaluation.

## Features
- Store algebraic equations
- Retrieve stored equations
- Evaluate equations with variables
- Supports +, -, *, /, ^ operators
- Supports parentheses

## API Endpoints

### Store Equation
POST /api/equations/store

Example:
{
 "equation":"x^2 + y^2 - 4"
}

### Evaluate Equation
POST /api/equations/{id}/evaluate

Example:
{
 "variables":{
  "x":2,
  "y":3
 }
}

## Run Application

mvn spring-boot:run

## Run Tests

mvn test

## Test APIs

Use Postman.

POST /api/equations/store
GET /api/equations
POST /api/equations/{id}/evaluate