import java.util.function.Function;

class exer8
{
    public static void main(String[] args)
    {
        Function<Double, Double> f1 = price -> price - 100;

        Function<Double, Double> f2 = price -> price * 1.10;

        System.out.println(f1.compose(f2).apply(1000.0));

        System.out.println(f1.andThen(f2).apply(1000.0));
    }
} 
