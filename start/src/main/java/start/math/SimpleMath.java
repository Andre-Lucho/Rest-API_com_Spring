package start.math;
import start.exception.UnsupportedMathOperationException;

public class SimpleMath {

    public Double sum(Double a,Double b){
        return a + b;
    }

    public Double substraction(Double a, Double b){
        return a - b;
    }

    public Double multiplication(Double a, Double b){
        return a * b;
    }

    public Double division(Double a, Double b){

        if(b == 0) {
            throw new UnsupportedMathOperationException("a number can't by divided by 0");
        } else {
            return a / b;
        }
    }

    public Double mean(Double a, Double b){
        return (a + b) / 2;
    }

    public Double squareroot(Double a){

        if (a < 0 ){
            throw new UnsupportedMathOperationException("There is no square root for real numbers");
        } else {
            return Math.sqrt(a);
        }
    }
}
