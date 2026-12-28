package start.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import start.exception.UnsupportedMathOperationException;

@RestController
@RequestMapping("/math") // 1
public class MathController {

    @GetMapping("/sum/{a}/{b}") // 2
    public Double sum(
            @PathVariable("a") String a,
            @PathVariable("b") String b){

        return convertToDouble(a) + convertToDouble(b);
    }

    @GetMapping("/substraction/{a}/{b}")
    public Double substraction(
            @PathVariable("a") String a,
            @PathVariable("b") String b){
        return convertToDouble(a) - convertToDouble(b);
    }

    @GetMapping("/multiplication/{a}/{b}")
    public Double multiplication(
            @PathVariable("a") String a,
            @PathVariable("b") String b){
        return convertToDouble(a) * convertToDouble(b);
    }

    @GetMapping("/division/{a}/{b}")
    public Double division(
            @PathVariable("a") String a,
            @PathVariable("b") String b){

        double number = convertToDouble(b);
        if(number == 0) {
            throw new UnsupportedMathOperationException("a number can't by divided by 0");
        } else {
            return convertToDouble(a) / convertToDouble(b);
        }
    }

    @GetMapping("/mean/{a}/{b}")
    public Double mean(
            @PathVariable("a") String a,
            @PathVariable("b") String b){
        return (convertToDouble(a) + convertToDouble(b)) / 2;
    }

    @GetMapping("/squareroot/{a}")
    public Double squareroot(
            @PathVariable("a") String a){

        double number = convertToDouble(a);
        if (number < 0 ){
            throw new UnsupportedMathOperationException("There is no square root for real numbers");
        }else {
            return Math.sqrt(convertToDouble(a));
        }
    }

    private Double convertToDouble(String strNumber) {
        if (strNumber == null || strNumber.isBlank())
            throw new UnsupportedMathOperationException("Please, set a numeric value not null or blank");

        String number = strNumber.replace(",", ".");
        if (!number.matches("[-+]?[0-9]*\\.?[0-9]+"))
            throw new UnsupportedMathOperationException("Please, set a numeric value");

        return Double.parseDouble(number);
    }
}

/*
@RequestMapping
1. RequestMapping aplicado a todos os métodos da classe:
//http://localhost:8080/math/

2.
//http://localhost:8080/math/sum/3/5...
a) Indicando um subcaminho dentro de '/math/' --> /sum/
b) esse subdomínio recebe as variáveis 'a' e 'b' via Path params

@PathVariable
Recupera dados da URL. Permite que o Controller lide com entradas de variáveis,
indicando onde as variáveis recebidas devem ser aplicadas no método 'sum'

*/
