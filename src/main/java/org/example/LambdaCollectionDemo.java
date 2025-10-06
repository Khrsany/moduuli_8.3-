package org.example;

import java.util.*;

public class LambdaCollectionDemo {
    public static void main(String[] args) {
        // Vaihe 1: luodaan lista kokonaisluvuista
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 5, 8, 20, 15, 3, 12));

        System.out.println("Original list:");
        numbers.forEach(n -> System.out.print(n + " "));
        System.out.println();

        // Vaihe 2: poistetaan parilliset luvut (jätetään vain parittomat)
        numbers.removeIf(n -> n % 2 == 0);

        System.out.println("\nAfter removing even numbers:");
        numbers.forEach(n -> System.out.print(n + " "));
        System.out.println();

        // Vaihe 3: tuplataan jokainen jäljellä oleva (pariton) luku
        numbers.replaceAll(n -> n * 2);

        System.out.println("\nAfter doubling odd numbers:");
        numbers.forEach(n -> System.out.print(n + " "));
        System.out.println();

        // Vaihe 4: lasketaan lukujen summa lambdan avulla
        final int[] sum = {0};
        numbers.forEach(n -> sum[0] += n);

        System.out.println("\nSum of all numbers: " + sum[0]);
    }
}
