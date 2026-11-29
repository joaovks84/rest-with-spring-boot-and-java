package com.github.joaovks84.rest_with_spring_boot_and_java.math;

public class SimpleMath {
    public Double soma(double num1, double num2){
        return num1 + num2;
    }
    public Double divisao(double num1, double num2) {

        return  num1 / num2;
    }
    public Double multiplicacao(double num1, double num2) {
        return num1 * num2;
    }
    public Double subtracao(double num1, double num2){
        return num1 - num2;
    }
    public Double media(double num1, double num2) {
        return (num1 + num2) /2;
    }
}
