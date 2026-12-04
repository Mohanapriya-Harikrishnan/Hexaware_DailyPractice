import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        ArrayList<Loan> loans = new ArrayList<>();

        loans.add(new Loan(101, "Rahul", "Home", 2500000, 8.5, 20, "Delhi", "Approved"));
        loans.add(new Loan(102, "Amit", "Car", 800000, 9.5, 5, "Mumbai", "Approved"));
        loans.add(new Loan(103, "Priya", "Personal", 300000, 12, 3, "Delhi", "Pending"));
        loans.add(new Loan(104, "Neha", "Education", 500000, 7.5, 7, "Pune", "Approved"));
        loans.add(new Loan(105, "Karan", "Home", 3500000, 8, 25, "Mumbai", "Approved"));
        loans.add(new Loan(106, "Sneha", "Car", 600000, 10, 5, "Delhi", "Rejected"));
        loans.add(new Loan(107, "Arjun", "Personal", 200000, 13, 2, "Pune", "Approved"));
        loans.add(new Loan(108, "Pooja", "Education", 700000, 7, 8, "Delhi", "Pending"));
        loans.add(new Loan(109, "Rohan", "Home", 4000000, 8.2, 20, "Mumbai", "Approved"));
        loans.add(new Loan(110, "Anjali", "Car", 900000, 9, 6, "Pune", "Approved"));
        loans.add(new Loan(111, "Mohit", "Personal", 450000, 11, 4, "Delhi", "Approved"));
        loans.add(new Loan(112, "Simran", "Education", 550000, 7.2, 5, "Mumbai", "Rejected"));
        loans.add(new Loan(113, "Vikas", "Home", 3000000, 8.7, 15, "Pune", "Pending"));
        loans.add(new Loan(114, "Divya", "Car", 750000, 9.8, 5, "Delhi", "Approved"));
        loans.add(new Loan(115, "Aman", "Personal", 250000, 12.5, 3, "Mumbai", "Approved"));


        // A. forEach() and filter()

        // Q1. Display all loan records
        System.out.println("\nQ1. All loan records");

        loans.stream()
             .forEach(p -> System.out.println(p));


        // Q2. Customers who have taken Home loan
        System.out.println("\nQ2. Home loan customers");

        loans.stream()
             .filter(p -> p.getLoanType().equals("Home"))
             .map(p -> p.getCustomerName())
             .forEach(p -> System.out.println(p));


        // Q3. Loan amount greater than 500000
        System.out.println("\nQ3. Loans above 500000");

        loans.stream()
             .filter(p -> p.getAmount() > 500000)
             .forEach(p -> System.out.println(p));


        // Q4. Display approved loans
        System.out.println("\nQ4. Approved loans");

        loans.stream()
             .filter(p -> p.getStatus().equals("Approved"))
             .forEach(p -> System.out.println(p));


        // Q5. Interest rate less than 9%
        System.out.println("\nQ5. Interest rate below 9%");

        loans.stream()
             .filter(p -> p.getInterestRate() < 9)
             .forEach(p -> System.out.println(p));


        // Q6. Personal loans from Delhi
        System.out.println("\nQ6. Personal loans from Delhi");

        loans.stream()
             .filter(p -> p.getLoanType().equals("Personal")
                       && p.getCity().equals("Delhi"))
             .forEach(p -> System.out.println(p));


        // B. map()

        // Q7. Display customer names
        System.out.println("\nQ7. Customer names");

        loans.stream()
             .map(p -> p.getCustomerName())
             .forEach(p -> System.out.println(p));


        // Q8. Display loan amounts
        System.out.println("\nQ8. Loan amounts");

        loans.stream()
             .map(p -> p.getAmount())
             .forEach(p -> System.out.println(p));


        // Q9. Customer names in uppercase
        System.out.println("\nQ9. Uppercase customer names");

        loans.stream()
             .map(p -> p.getCustomerName().toUpperCase())
             .forEach(p -> System.out.println(p));


        // Q10. Increase loan amount by 50000
        System.out.println("\nQ10. Increased loan amounts");

        loans.stream()
             .map(p -> p.getAmount() + 50000)
             .forEach(p -> System.out.println(p));


        // C. sorted() and distinct()

        // Q11. Sort loan amount in ascending order
        System.out.println("\nQ11. Amount ascending order");

        loans.stream()
             .sorted(Comparator.comparing(p -> p.getAmount()))
             .forEach(p -> System.out.println(p));


        // Q12. Sort loan amount in descending order
        System.out.println("\nQ12. Amount descending order");

        loans.stream()
             .sorted(Comparator.comparing(Loan::getAmount).reversed())
             .forEach(p -> System.out.println(p));


        // Q13. Sort customer names alphabetically
        System.out.println("\nQ13. Customer name sorting");

        loans.stream()
             .sorted(Comparator.comparing(p -> p.getCustomerName()))
             .forEach(p -> System.out.println(p));


        // Q14. Unique loan types
        System.out.println("\nQ14. Unique loan types");

        loans.stream()
             .map(p -> p.getLoanType())
             .distinct()
             .forEach(p -> System.out.println(p));


        // Q15. Unique cities
        System.out.println("\nQ15. Unique cities");

        loans.stream()
             .map(p -> p.getCity())
             .distinct()
             .forEach(p -> System.out.println(p));


        // D. count(), min() and max()

        // Q16. Count approved loans
        System.out.println("\nQ16. Approved loan count");

        long count = loans.stream()
                          .filter(p -> p.getStatus().equals("Approved"))
                          .count();

        System.out.println(count);


        // Q17. Loan with minimum amount
        System.out.println("\nQ17. Minimum loan amount");

        loans.stream()
             .min(Comparator.comparing(p -> p.getAmount()))
             .ifPresent(p -> System.out.println(p));


        // Q18. Loan with maximum amount
        System.out.println("\nQ18. Maximum loan amount");

        loans.stream()
             .max(Comparator.comparing(p -> p.getAmount()))
             .ifPresent(p -> System.out.println(p));


        // Q19. Customer with highest interest rate
        System.out.println("\nQ19. Highest interest rate customer");

        loans.stream()
             .max(Comparator.comparing(p -> p.getInterestRate()))
             .ifPresent(p -> System.out.println(
                 p.getCustomerName() + " " + p.getInterestRate()));


        // Q20. Loan with longest duration
        System.out.println("\nQ20. Longest duration loan");

        loans.stream()
             .max(Comparator.comparing(p -> p.getDuration()))
             .ifPresent(p -> System.out.println(p));


        // E. reduce() and collect()

        // Q21. Total loan amount
        System.out.println("\nQ21. Total loan amount");

        double total = loans.stream()
                            .map(p -> p.getAmount())
                            .reduce(0.0, (a, b) -> a + b);

        System.out.println(total);


        // Q22. Collect approved loans into a new list
        System.out.println("\nQ22. Approved loan list");

        List<Loan> approvedList = loans.stream()
                .filter(p -> p.getStatus().equals("Approved"))
                .collect(Collectors.toList());

        approvedList.forEach(p -> System.out.println(p));


        // F. groupingBy()

        // Q23. Group by loan type and count
        System.out.println("\nQ23. Loan type wise count");

        Map<String, Long> typeCount = loans.stream()
                .collect(Collectors.groupingBy(
                    p -> p.getLoanType(),
                    Collectors.counting()));

        System.out.println(typeCount);


        // Q24. Group by city and calculate total amount
        System.out.println("\nQ24. City wise total loan amount");

        Map<String, Double> cityTotal = loans.stream()
                .collect(Collectors.groupingBy(
                    p -> p.getCity(),
                    Collectors.summingDouble(p -> p.getAmount())));

        System.out.println(cityTotal);


        // Q25. Maximum loan amount in each loan type

System.out.println("\nQ25. Maximum amount by loan type");

Map<String, Optional<Loan>> maxAmount = loans.stream()
        .collect(Collectors.groupingBy(
                p -> p.getLoanType(),
                Collectors.maxBy(
                        Comparator.comparingDouble(Loan::getAmount))));

maxAmount.forEach((type, loan) ->
        System.out.println(type + " : " + loan.get().getAmount()));

    }
}
