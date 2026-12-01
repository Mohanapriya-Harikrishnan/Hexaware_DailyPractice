class Movie
{
    int movieId;
    String movieName;
    String category;
    double ticketPrice;

    Movie(int movieId, String movieName,
          String category, double ticketPrice)
    {
        this.movieId = movieId;
        this.movieName = movieName;
        this.category = category;
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString()
    {
        return movieId + " " + movieName + " "
               + category + " " + ticketPrice;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(!(obj instanceof Movie))
            return false;

        Movie m = (Movie) obj;

        return this.movieId == m.movieId;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(movieId);
    }
}

public class exer6
{
    public static void main(String[] args)
    {
        Movie m1 = new Movie(101, "Interstellar",
                             "Sci-Fi", 250);

        Movie m2 = new Movie(101, "Interstellar",
                             "Sci-Fi", 250);

        System.out.println(m1);
        System.out.println(m1.equals(m2));
        System.out.println(m1.hashCode());
        System.out.println(m2.hashCode());
    }
}