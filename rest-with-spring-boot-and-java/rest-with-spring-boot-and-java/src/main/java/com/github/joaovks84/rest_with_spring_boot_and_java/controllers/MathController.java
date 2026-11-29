package com.github.joaovks84.rest_with_spring_boot_and_java.controllers;

import com.github.joaovks84.rest_with_spring_boot_and_java.math.SimpleMath;
import com.github.joaovks84.rest_with_spring_boot_and_java.request.converters.NumberConverter;
import com.github.joaovks84.rest_with_spring_boot_and_java.exception.UnsuportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/Math")
public class MathController {
    private final NumberConverter conversore = new NumberConverter();
    private final SimpleMath math = new SimpleMath();
    @RequestMapping("/Sum/{num1}/{num2}")
    public Double soma(
            @PathVariable("num1") String num1,
            @PathVariable("num2") String num2
    ) throws Exception{
        if (!conversore.isNumeric(num1) || !conversore.isNumeric(num2)) throw new UnsuportedMathOperationException("Please set a numeric value");
        return math.soma(Double.parseDouble(num1), Double.parseDouble(num2));
    }
    @RequestMapping("/Div/{num1}/{num2}")
    public Double divisao(
            @PathVariable("num1") String num1,
            @PathVariable("num2") String num2
    ) throws Exception{
        if(!conversore.isNumeric(num1) || !conversore.isNumeric(num2)) throw new UnsuportedMathOperationException("Please set a numeric value");
        return math.divisao(Double.parseDouble(num1), Double.parseDouble(num2));
    }
    @RequestMapping("/Multi/{num1}/{num2}")
    public Double multiplicacao(
            @PathVariable("num1") String num1,
            @PathVariable("num2") String num2
    ) throws Exception{
        if(!conversore.isNumeric(num1) || !conversore.isNumeric(num2)) throw new UnsuportedMathOperationException("Please set a numeric value");
        return math.multiplicacao(Double.parseDouble(num1), Double.parseDouble(num2));
    }
    @RequestMapping("/Sub/{num1}/{num2}")
    public Double subtracao(
            @PathVariable("num1") String num1,
            @PathVariable("num2") String num2
    ) throws Exception{
        if (!conversore.isNumeric(num1) || !conversore.isNumeric(num2)) throw new UnsuportedMathOperationException("Please set a numeric value");
        return math.subtracao(Double.parseDouble(num1), Double.parseDouble(num2));
    }
    @RequestMapping("/Med/{num1}/{num2}")
    public Double media(
            @PathVariable("num1") String num1,
            @PathVariable("num2") String num2
    ) throws Exception{
        if(!conversore.isNumeric(num1) || !conversore.isNumeric(num2)) throw new UnsuportedMathOperationException("Please set a numeric value");
        return math.media(conversore.convertToDouble(num1), conversore.convertToDouble(num2)/2);
    }

}