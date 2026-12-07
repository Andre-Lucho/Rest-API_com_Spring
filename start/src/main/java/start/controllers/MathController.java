package start.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import start.exception.UnsupportedMathOperationException;

import java.util.Locale;

@RestController
@RequestMapping("/math") // 1
public class MathController {
    static { Locale.setDefault(Locale.US);}

    @RequestMapping("/sum/{numberOne}/{numberTwo}") // 2
    public Double sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo )
            {
        if(!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please, set a numeric value");

        //return Double.parseDouble(numberOne) + Double.parseDouble(numberTwo);
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }

    private Double convertToDouble(String strNumber) throws IllegalArgumentException{
        if(strNumber == null || strNumber.isEmpty())
            throw new UnsupportedMathOperationException("Please, set a numeric value");

        return Double.parseDouble(strNumber.replace(",", "."));
    }

    private boolean isNumeric(String strNumber){
        if(strNumber == null || strNumber.isEmpty()) return false;
        String number = strNumber.replace(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }

}

/*
@RequestMapping
1. RequestMapping aplicado a todos os métodos da classe:
//http://localhost:8080/math/

2.
//http://localhost:8080/math/sum/3/5...
a) Indicando um subcaminho dentro de '/math/' --> /sum/
b) esse subdomínio recebe as variáveis 'numberOne' e 'numberTwo' via Path params

@PathVariable
Recupera dados da URL. Permite que o Controller lide com entradas de variáveis,
indicando onde as variáveis recebidas devem ser aplicadas no método 'sum'

*/
