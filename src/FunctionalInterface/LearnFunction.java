package FunctionalInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class LearnFunction {
    static void main() {
        List<String> names = new ArrayList();
        names.add("Abhay");
        names.add("Vishal");
        names.add("Vivek");
        names.add("Pulkit");

        Function<String, Integer>  length = s->s.length();

        Integer text = length.apply(names.get(3));
        System.out.println(text);


    }


}
