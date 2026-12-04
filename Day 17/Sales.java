import java.util.ArrayList;
import java.util.List;

class Sales {
    public static void main(String[] args) {

        List<Integer> sales = new ArrayList<>();

        sales.add(20000);
        sales.add(3000);
        sales.add(40000);
        sales.add(60000);
        sales.add(70000);
        sales.add(-4000);
        sales.add(-100);

        // 1. Show sales >= 20000
        System.out.println("Sales >= 20000:");

        sales.stream().filter(i -> i >= 20000)
             .forEach(i -> System.out.println(i));

        // 2. Calculate 5% of sales
        System.out.println("5% of sales:");

        sales.stream().map(i -> i * 0.05)
             .forEach(i -> System.out.println(i));

        // 3. Show sales <= 20000
        System.out.println("Sales <= 20000:");

        sales.stream().filter(i -> i <= 20000)
             .forEach(i -> System.out.println(i));

        // 4. Show sales between 10000 and 30000
        System.out.println("Sales between 10000 and 30000:");

        sales.stream().filter(i -> i >= 10000 && i <= 30000)
             .forEach(i -> System.out.println(i));
             
    }
}