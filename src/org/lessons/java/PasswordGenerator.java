package org.lessons.java;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("inserisci il tuo nome :");

        String name = in.nextLine();

        System.out.println("inserisci il tuo cognome :");

        String surname = in.nextLine();

        System.out.println("inserisci il tuo colore preferito :");

        String favoriteColor = in.nextLine();

        System.out.println("inserisci il tuo giorno di nascita :");

        int dayOfBirth = in.nextInt();

        System.out.println("inserisci il tuo mese di nascita :");

        int mounthOfBirth = in.nextInt();

        System.out.println("inserisci il tuo anno di nascita :");

        int yearOfBirth = in.nextInt();

        int sumBirth = dayOfBirth + mounthOfBirth + yearOfBirth;

        System.out.println("la tua password è : " + name + "-" + surname + "-" + favoriteColor + "-" + sumBirth);

    }
}
