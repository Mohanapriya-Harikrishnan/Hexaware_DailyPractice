import java.util.function.BiFunction;
@FunctionalInterface
interface Salary {
    double calculate(double a, double b);
}

public class exer3 {
    public static void main(String[] args) {

        
        Salary bonus = (a, b) -> a + (a * b / 100);
        System.out.println("Bonus salary: " + bonus.calculate(30000, 10));

        
        Salary tax = (a, b) -> a - (a * b / 100);
        System.out.println("After tax: " + tax.calculate(30000, 5));

        
        Salary overtime = (a, b) -> a * b;
        System.out.println("Overtime pay: " + overtime.calculate(10, 200));

    
        Salary annual = (a, b) -> a * b;
        System.out.println("Annual salary: " + annual.calculate(30000, 12));

        
        Salary leave = (a, b) -> a - b;
        System.out.println("After deduction: " + leave.calculate(30000, 1000));

        
        Salary increment = (a, b) -> a + b;
        System.out.println("Incremented salary: " + increment.calculate(30000, 5000));
    }
}