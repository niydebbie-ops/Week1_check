
package ug.scoops;

public class Task2Main {

    public static void main(String[] args) {

        Serving first = new Cone();
        Serving second = new Tub();

        System.out.println(
                first.name() + " costs " + first.price()
        );

        System.out.println(
                second.name() + " costs " + second.price()
        );
    }
}

