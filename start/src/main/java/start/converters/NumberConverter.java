package start.converters;

import start.exception.UnsupportedMathOperationException;

public class NumberConverter {

    public static Double convertToDouble(String strNumber) {
        if (strNumber == null || strNumber.isBlank())
            throw new UnsupportedMathOperationException("Please, set a numeric value not null or blank");

        String number = strNumber.replace(",", ".");
        if (!number.matches("[-+]?[0-9]*\\.?[0-9]+"))
            throw new UnsupportedMathOperationException("Please, set a numeric value");

        return Double.parseDouble(number);
    }
}
