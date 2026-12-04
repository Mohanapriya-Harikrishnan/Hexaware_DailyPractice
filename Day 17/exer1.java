import java.util.function.Consumer;

class exer1 {
    public static void main(String[] args) {

        Consumer<Double> c1 = salary ->
            System.out.println("Salary: " + salary);

        Consumer<Double> c2 = salary ->
            System.out.println("Bonus: " + salary * 0.05);

        c1.andThen(c2).accept(30000.0);
    }
}