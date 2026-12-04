import java.util.function.Function;

class exer7
{
    public static void main(String[] args)
    {
        Function<Double, Double> f = salary -> salary * 0.05;

        System.out.println(f.apply(30000.0));
    }
} 
