package start.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping("/math") // 1. RequestMapping aplicado a todos os métodos da classe
public class MathController {

    static {
        Locale.setDefault(Locale.US);
    }
    //http://localhost:8080/math/sum/3/5...

    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    // 2. RequestMapping
    // a) indicando um subcaminho dentro de '/math/' --> /sum/
    // b) esse subdomínio recebe as variáveis 'numberOne' e 'numberTwo' via url
    public Double sum(
    // @PathVariable = indica onde as variáveis recebidas devem ser aplicadas no método 'sum'
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo )
            throws IllegalArgumentException {

        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
            throw new IllegalArgumentException();
        }
        //return Double.parseDouble(numberOne) + Double.parseDouble(numberTwo);
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }

    private Double convertToDouble(String strNumber) throws IllegalArgumentException{
        if(strNumber == null || strNumber.isEmpty()) throw new IllegalArgumentException();
        return Double.parseDouble(strNumber);

    }

    private boolean isNumeric(String strNumber){
        if(strNumber == null || strNumber.isEmpty()) return false;
        // sem o Locale.setDefault:
        //String number = strNumber.replace(",", ".");
        return strNumber.matches("[-+]?[0-9]*\\.?[0-9]+");
    }

}
