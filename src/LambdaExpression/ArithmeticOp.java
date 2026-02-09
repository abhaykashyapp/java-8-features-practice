package LambdaExpression;
@FunctionalInterface
interface Multiply{
     void multiply(int a , int b);
}


public class ArithmeticOp {
    static void main() {
        Multiply m = (a,b)-> System.out.println(a*b);
        m.multiply(4,5);

    }
}
