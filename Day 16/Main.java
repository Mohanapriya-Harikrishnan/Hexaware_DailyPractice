import java.util.*;

class Movie implements Comparable<Movie> {
    String name;
    int price;

    Movie(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public int compareTo(Movie m) {
        return Integer.compare(this.price, m.price);
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Movie> list = new ArrayList<>();

        list.add(new Movie("Leo", 200));
        list.add(new Movie("Vikram", 150));
        list.add(new Movie("Jailer", 180));

        Collections.sort(list);

        for(Movie m : list) {
            System.out.println(m.name + " " + m.price);
        }
    }
}