package org.example;

import java.util.*;

public class LambdaSortingDemo {
    public static void main(String[] args) {
        // Vaihe 2: luodaan henkilölista
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 25, "New York"));
        people.add(new Person("Bob", 32, "London"));
        people.add(new Person("Charlie", 28, "New York"));
        people.add(new Person("Diana", 40, "Paris"));
        people.add(new Person("Ethan", 22, "Berlin"));

        System.out.println("Original list:");
        for (Person p : people) {
            System.out.println(p);
        }

        // Vaihe 3: järjestetään iän mukaan nousevasti
        people.sort((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()));

        System.out.println("\nSorted by age:");
        for (Person p : people) {
            System.out.println(p);
        }

        // Vaihe 4: suodatetaan kaupungin perusteella (vain New York)
        people.removeIf(person -> !person.getCity().equalsIgnoreCase("New York"));

        System.out.println("\nPeople from New York:");
        for (Person p : people) {
            System.out.println(p);
        }
    }
}
