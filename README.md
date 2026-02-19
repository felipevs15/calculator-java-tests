# Java Calculator – Test Generation and Mutation Analysis

## Academic Context

This project was developed as part of the course:

**Inteligência Artificial na Engenharia de Software**  
Specialization in Software Project Management in the Era of Sensor Data and AI  
Federal University of Juiz de Fora (UFJF)

## Project Base

The application under test is based on the open-source project:

https://github.com/OpenGenus/calculator-in-java

The original source code was used as the System Under Test (SUT) for experimentation with automated test generation techniques.

## Objective

The objective of this work is to compare different test generation approaches:

- EvoSuite (automated test generation)
- LLM-assisted test generation

The evaluation was performed using mutation testing with PIT.

## Structure

- `/src` → Original application source code
- `/evosuite` → Automatically generated test suite
- `/llm` → LLM-assisted test suite