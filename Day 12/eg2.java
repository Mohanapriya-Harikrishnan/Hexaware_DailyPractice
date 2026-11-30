import java.util.Scanner;

public class example2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Name = sc.next();
        String password = sc.next();
        if(Name.equals("ADMIN") && password.equals("admin123")){
            System.out.println("Correct User");
        }else{
            System.out.println("Incorrect User");
        }
    }
}
 