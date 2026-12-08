
package ug.scoops;

public class Task4Main {

    public static void main(String[] args) {

        try {

            Customer customer = new Customer("", "0700000000");

            System.out.println("Customer created: " + customer.name());

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Could not create customer: " + e.getMessage()
            );
        }

        System.out.println("Program still running");
    }
}

