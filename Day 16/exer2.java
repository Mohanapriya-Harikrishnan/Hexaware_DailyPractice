import java.util.*;

class Product {
    String name;
    int price;

    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

class NameComparator implements Comparator<Product> {
    public int compare(Product p1, Product p2) {
        return p1.name.compareTo(p2.name);
    }
}

public class exer2 {
    public static void main(String[] args) {

        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product("Laptop", 50000));
        list.add(new Product("Mobile", 20000));
        list.add(new Product("Watch", 5000));

        Collections.sort(list, new NameComparator());

        for(Product p : list) {
            System.out.println(p.name + " " + p.price);
        }
    }
}