import java.util.function.Predicate;

class exer5
{
    public static void main(String[] args)
    {
        Predicate<Integer> p = age -> age >= 18;

        System.out.println(p.test(34));
    }
}