import java.util.*;
class exer9
{
    public static void main(String[] args)
    {
        String str1 = "asha";
        String str2 = "asha";

        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));

        str2 = new String("asha");

        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));
    }
} 
    

