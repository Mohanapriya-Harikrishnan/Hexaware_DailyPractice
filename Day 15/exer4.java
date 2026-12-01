class Employee
{
    int employeeId;
    String employeeName;
    String department;

    Employee(int employeeId, String employeeName,
             String department)
    {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(employeeId);
    }
}

public class exer4
{
    public static void main(String[] args)
    {
        Employee e1 = new Employee(101, "Arun", "IT");
        Employee e2 = new Employee(102, "Riya", "HR");

        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());
    }
}