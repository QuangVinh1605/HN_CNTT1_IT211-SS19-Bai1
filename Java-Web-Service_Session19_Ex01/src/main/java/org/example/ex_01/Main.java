package org.example.ex_01;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        Date now = new Date();

        long expirationMs = TimeUnit.MINUTES.toMillis(15);

        Date expiryDate = new Date(
                now.getTime() + expirationMs
        );

        System.out.println("Current Time : " + now);
        System.out.println("Expiry Time  : " + expiryDate);

        long diffMinutes =
                (expiryDate.getTime() - now.getTime())
                        / (1000 * 60);

        System.out.println("Token expires after: "
                + diffMinutes + " minutes");
    }
}
