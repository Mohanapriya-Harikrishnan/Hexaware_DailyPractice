class Product
{
    int productId;
    String productName;
    double price;

    Product(int productId, String productName,
            double price)
    {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(!(obj instanceof Product))
            return false;

        Product p = (Product) obj;

        return this.productId == p.productId;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(productId);
    }
}

public class exer3
{
    public static void main(String[] args)
    {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(101, "Laptop", 50000);

        System.out.println(p1 == p2);
        System.out.println(p1.equals(p2));
    }
}