
package ug.scoops;

import java.math.BigDecimal;

public class Task1Main {

    public static void main(String[] args) {

        Flavour vanilla = new Flavour(
                "Vanilla",
                new BigDecimal("2000"));

        System.out.println(
                vanilla.getName() + " costs " + vanilla.getPrice()
        );
    }
}

