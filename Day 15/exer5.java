class Customer
{
    int customerId;
    String customerName;
    String city;

    Customer(int customerId, String customerName,
             String city)
    {
        this.customerId = customerId;
        this.customerName = customerName;
        this.city = city;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(!(obj instanceof Customer))
            return false;

        Customer c = (Customer) obj;

        return this.customerId == c.customerId;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(customerId);
    }
}

public class exer5
{
    public static void main(String[] args)
    {
        Customer c1 = new Customer(101, "Priya", "Chennai");
        Customer c2 = new Customer(101, "Priya", "Chennai");
        Customer c3 = new Customer(102, "Arun", "Madurai");

        System.out.println(c1.equals(c2));
        System.out.println(c1.equals(c3));

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
        System.out.println(c3.hashCode());
    }
}