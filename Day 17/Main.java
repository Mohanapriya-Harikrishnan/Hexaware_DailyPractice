import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", 55000, 10, "Delhi"));
        products.add(new Product(102, "Mouse", 500, 50, "Mumbai"));
        products.add(new Product(103, "Keyboard", 1200, 30, "Pune"));
        products.add(new Product(104, "Monitor", 12000, 15, "Delhi"));
        products.add(new Product(105, "Printer", 8500, 8, "Chennai"));
        products.add(new Product(106, "Mobile", 25000, 20, "Mumbai"));
        products.add(new Product(107, "Tablet", 18000, 12, "Pune"));
        products.add(new Product(108, "Headphones", 2000, 40, "Delhi"));
        products.add(new Product(109, "Speaker", 3500, 25, "Chennai"));
        products.add(new Product(110, "Webcam", 1500, 18, "Mumbai"));

        for (Product p : products) {
            System.out.println(p);
        }
       /*products.stream()
        .filter(p -> p.getCity().equals("Delhi"))
        .forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));
        products.stream()
        .filter(p -> p.getPrice() >= 2000 && p.getPrice() <= 30000)
        .forEach(p -> System.out.println(p.getName()));
        products.stream()
        .filter(p -> p.getName().equals("Printer"))
        .forEach(p -> System.out.println(p.getPrice()));*/
        List<Product> newList = products.stream()
        .filter(p -> p.getQty() > 20)
        .collect(Collectors.toList());

newList.forEach(p -> System.out.println(p));
    }
}