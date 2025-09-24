package com.pluralsight;

public class JAVA {
    public static void main(String[] args) {
        float value = 1234.567f;
        int wholeNumber = Math.round(value);
        System.out.println(wholeNumber);

        double expressResult = 1 - 2 * Math.pow(2,2);
        System.out.println(expressResult);

        int firstNumber = 5;
        int secondNumber = 10;

        int minNumber = Math.min(firstNumber,secondNumber);
        System.out.println(minNumber);

        int maxNumber = Math.max(firstNumber,secondNumber);
        System.out.println(maxNumber);

        int answer = 0;
        answer = answer + 10; //answer += 10
        answer -= 5;
        answer %= 5;
        answer /= 2;
        answer *= 2;
        answer++; //answer += 1




    }
}
