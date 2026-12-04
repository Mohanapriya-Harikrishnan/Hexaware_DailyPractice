import java.util.function.Predicate;
class exer6
{
public static void main(String[] args) {
 
	Predicate<Integer> p1 = age -> age >= 18;
	Predicate<Integer> p2 = age -> age <=60;
 
	Predicate<Integer> p3=p1.and(p2);
	System.out.println(p3.test(50));
}
} 