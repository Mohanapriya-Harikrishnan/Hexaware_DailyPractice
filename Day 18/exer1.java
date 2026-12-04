import java.util.Scanner;
import java.util.InputMismatchException;

public class exer1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] price = {500, 1000, 2000};

        try {
            System.out.println("0 - Silver");
            System.out.println("1 - Gold");
            System.out.println("2 - Platinum");

            System.out.print("Select ticket category: ");
            int category = sc.nextInt();

            System.out.print("Enter number of people: ");
            int people = sc.nextInt();

            int amount = price[category] / people;

            System.out.println("Amount per person: " + amount);
            System.out.println("Booking successful!");
        }

        catch (ArithmeticException e) {
            System.out.println("Number of people cannot be zero.");
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid ticket category.");
        }

        catch (InputMismatchException e) {
            System.out.println("Please enter numbers only.");
        }

        finally {
            System.out.println("Thank you for visiting!");
            sc.close();
        }
    }
}