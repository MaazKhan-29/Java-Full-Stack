package B_Optional.Implementation;

import java.util.Optional;

public class OptionalExamples {

    public static void main(String[] args) {

        /*
        ==========================================================
                Creating Optional Objects
        ==========================================================
         */

        System.out.println("===== Creating Optional Objects =====");

        Optional<String> optional1 = Optional.of("Maaz");
        System.out.println("Optional.of()          : " + optional1);

        Optional<String> optional2 = Optional.ofNullable("Mumbai");
        System.out.println("Optional.ofNullable()  : " + optional2);

        Optional<String> optional3 = Optional.ofNullable(null);
        System.out.println("Optional.ofNullable(null): " + optional3);

        Optional<String> optional4 = Optional.empty();
        System.out.println("Optional.empty()       : " + optional4);

        /*
        ==========================================================
                Checking Methods
        ==========================================================
         */

        System.out.println("\n===== Checking Methods =====");

        System.out.println("isPresent() : " + optional1.isPresent());

        System.out.println("isEmpty()   : " + optional4.isEmpty());

        /*
        ==========================================================
                Retrieving Values
        ==========================================================
         */

        System.out.println("\n===== Retrieving Values =====");

        System.out.println("get() : " + optional1.get());

        System.out.println(
                "orElse() : " +
                        optional4.orElse("Default Value")
        );

        System.out.println(
                "orElseGet() : " +
                        optional4.orElseGet(() -> "Generated Default")
        );

        try {

            optional4.orElseThrow(
                    () -> new RuntimeException("Value Not Found")
            );

        } catch (RuntimeException exception) {

            System.out.println(exception.getMessage());

        }

        /*
        ==========================================================
                Transformation Methods
        ==========================================================
         */

        System.out.println("\n===== map() =====");

        Optional<String> upperCase =
                optional1.map(String::toUpperCase);

        System.out.println(upperCase);

        /*
        ==========================================================
                filter()
        ==========================================================
         */

        System.out.println("\n===== filter() =====");

        Optional<String> filtered =
                optional1.filter(
                        name -> name.startsWith("M")
                );

        System.out.println(filtered);

        /*
        ==========================================================
                flatMap()
        ==========================================================
         */

        System.out.println("\n===== flatMap() =====");

        Optional<String> flatMapped =
                optional1.flatMap(
                        value -> Optional.of(value.toUpperCase())
                );

        System.out.println(flatMapped);

        /*
        ==========================================================
                ifPresent()
        ==========================================================
         */

        System.out.println("\n===== ifPresent() =====");

        optional1.ifPresent(System.out::println);

        /*
        ==========================================================
                Chaining Methods
        ==========================================================
         */

        System.out.println("\n===== Chaining Methods =====");

        String result =
                Optional.of("java")
                        .map(String::toUpperCase)
                        .filter(name -> name.startsWith("J"))
                        .orElse("Not Found");

        System.out.println(result);

        /*
        ==========================================================
                Optional with Null Value
        ==========================================================
         */

        System.out.println("\n===== Handling Null Value =====");

        String city = null;

        String output =
                Optional.ofNullable(city)
                        .orElse("Mumbai");

        System.out.println(output);

    }

}