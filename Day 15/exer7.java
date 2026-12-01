@FunctionalInterface
interface MovieBooking
{
    void bookTicket(String movie);

    static void cancellationPolicy()
    {
        System.out.println("Tickets cannot be cancelled after booking");
    }

    default void confirmation()
    {
        System.out.println("Booking confirmed. Enjoy your movie!");
    }
}

public class exer7
{
    public static void main(String[] args)
    {
        MovieBooking m = movie ->
            System.out.println("Ticket booked for " + movie);

        MovieBooking.cancellationPolicy();

        m.bookTicket("Interstellar");

        m.confirmation();
    }
} 
    

