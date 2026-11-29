package com.github.joaovks84.rest_with_spring_boot_and_java.request.converters;

import com.github.joaovks84.rest_with_spring_boot_and_java.exception.UnsuportedMathOperationException;

public class NumberConverter {
    public static Double convertToDouble(String strNum) throws Exception{
        if (strNum == null || strNum.isEmpty()) throw new UnsuportedMathOperationException("Please set a numeric value");
        String number = strNum.replace(",",".");
        return Double.parseDouble(number);
    }
    public static boolean isNumeric(String strNum) {
        if(strNum == null || strNum.isEmpty()){
            return false;
        }
        String number = strNum.replace(",",".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
