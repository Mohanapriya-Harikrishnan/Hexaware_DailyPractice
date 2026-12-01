import java.util.ArrayList;

class exer10 {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();

        l1.add(1);
        l1.add(-2);
        l1.add(20);
        l1.add(50);
        l1.add(-90);
        l1.add(-2);
        l1.add(20);

        ArrayList<Integer> positive = new ArrayList<>();
        ArrayList<Integer> negative = new ArrayList<>();

        for (int i = 0; i < l1.size(); i++) {
            int num = l1.get(i);

            if (num > 0) {
                positive.add(num);
            } else if (num < 0) {
                negative.add(num);
            }
        }

        System.out.println(positive);
        System.out.println(negative);
    }
} 