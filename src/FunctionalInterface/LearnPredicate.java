package FunctionalInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class LearnPredicate {


    static void main() {

        List<Integer> num = new ArrayList();
num.add(-1);
num.add(-2);
num.add(3);
num.add(1);
num.add(5);
num.add(0);


        Predicate<Integer> even = n-> n%2==0;
        Predicate<Integer> postive = n-> n>=0;
        Predicate<Integer> evenAndPositive = even.and(postive);

        boolean test1 = even.and(postive).test(34);
        boolean test2 = evenAndPositive.test(-1);
        boolean test3 = evenAndPositive.test(0);

        System.out.println(test1);
        System.out.println(test2);
        System.out.println(test3);
    }
}
