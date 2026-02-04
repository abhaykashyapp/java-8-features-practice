package LambdaExpression;
@FunctionalInterface
interface Calculator {
//    void switchOn();
void multiply(int a , int b);
}



public class CalculatorImpl {
    static void main() {
        Calculator switchedOn = (a,b) -> System.out.println(a*b);
        switchedOn.multiply(45,565);
    }
}
