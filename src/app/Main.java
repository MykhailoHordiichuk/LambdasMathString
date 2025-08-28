package app;

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

        MathOperation addOp = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };

        StringManipulator toUpper = s -> s.toUpperCase();

        Function<String, Integer> countFunc = StringListProcessor::countUppercase;

        Supplier<Integer> randomSupplier = () -> RandomNumberGenerator.generateRandomNumber(1, 100);

        System.out.println("addOp.operate(3, 5) = " + addOp.operate(3, 5));
        System.out.println("toUpper.manipulate(\"HomeWoRk16\") = " + toUpper.manipulate("HomeWoRk16"));
        System.out.println("countUppercase(\"HomeWoRk16\") = " + countFunc.apply("HomeWoRk16"));
        System.out.println("random 1..100 = " + randomSupplier.get());
    }
}