package com.day1proj2;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        User u1 = new User(1,"Martha", "martha2006@gmail.com");
        User u2 = new User(2, "Christiana", "christi2345@gmail.com");

        Ticket t1 = new Ticket(1, "Login issue", "Unable to login towards the account", "Open", u1);
        Ticket t2 = new Ticket(2, "Payment failed", "Unable to process the payment", "In progress", u2);
        Ticket t3 = new Ticket(3, "Bug report", "Bug during application proccessing", "Closed", u1);

        t1.displayDetails();

        System.out.println();

        t2.displayDetails();

        System.out.println();

        t3.displayDetails();

    }
}
