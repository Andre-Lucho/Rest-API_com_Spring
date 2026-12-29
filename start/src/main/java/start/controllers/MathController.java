package start.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import start.math.SimpleMath;

import static start.converters.NumberConverter.convertToDouble;

@RestController
@RequestMapping("/math") // 1
public class MathController {

    // sem injeção de dependência
    SimpleMath math = new SimpleMath();

    @GetMapping("/sum/{a}/{b}") // 2
    public Double sum(
            @PathVariable("a") String a,
            @PathVariable("b") String b){

        return math.sum(convertToDouble(a), convertToDouble(b));
    }

    @GetMapping("/substraction/{a}/{b}")
    public Double substraction(
            @PathVariable("a") String a,
            @PathVariable("b") String b){

        return math.substraction(convertToDouble(a), convertToDouble(b));
    }

    @GetMapping("/multiplication/{a}/{b}")
    public Double multiplication(
            @PathVariable("a") String a,
            @PathVariable("b") String b){

        return math.multiplication(convertToDouble(a),convertToDouble(b));
    }

    @GetMapping("/division/{a}/{b}")
    public Double division(
            @PathVariable("a") String a,
            @PathVariable("b") String b){

        return math.division(convertToDouble(a), convertToDouble(b));
    }

    @GetMapping("/mean/{a}/{b}")
    public Double mean(
            @PathVariable("a") String a,
            @PathVariable("b") String b){

       return math.mean(convertToDouble(a), convertToDouble(b));
    }

    @GetMapping("/squareroot/{a}")
    public Double squareroot(
            @PathVariable("a") String a){

        return math.squareroot(convertToDouble(a));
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
