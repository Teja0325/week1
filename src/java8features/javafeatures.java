package java8features;

import java.time.*;
import java.util.*;
import java.util.stream.*;

@FunctionalInterface
interface Calculator {
    int add(int a, int b);
}

interface Vehicle {
    default void start() {
        System.out.println("Vehicle Started");
    }

    static void stop() {
        System.out.println("Vehicle Stopped");
    }
}

class Car implements Vehicle {
}

public class javafeatures {

    public static void main(String[] args) {

        System.out.println(" Lambda Expression ");
        Calculator c = (a, b) -> a + b;
        System.out.println("Sum = " + c.add(10, 20));

        System.out.println("Method Reference & forEach ");
        List<String> names = Arrays.asList("Teja", "Rahul", "Kiran");
        names.forEach(System.out::println);

        System.out.println(" Stream API ");
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);
        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(System.out::println);

        System.out.println(" Optional ");
        String name = null;
        Optional<String> obj = Optional.ofNullable(name);
        System.out.println(obj.orElse("No Name Found"));

        System.out.println("\n Default Method");
        Car car = new Car();
        car.start();

        System.out.println("Static Method ");
        Vehicle.stop();

        System.out.println("Date & Time API ");
        System.out.println("Date : " + LocalDate.now());
        System.out.println("Time : " + LocalTime.now());
        System.out.println("DateTime : " + LocalDateTime.now());

        System.out.println(" Base64 ");
        String text = "Java8";
        String encoded = Base64.getEncoder().encodeToString(text.getBytes());
        System.out.println("Encoded : " + encoded);

        String decoded = new String(Base64.getDecoder().decode(encoded));
        System.out.println("Decoded : " + decoded);

        System.out.println(" Parallel Stream");
        numbers.parallelStream().forEach(System.out::println);

        System.out.println(" Collectors ");
        List<String> upper = names.stream()
                                  .map(String::toUpperCase)
                                  .collect(Collectors.toList());

        System.out.println(upper);
    }
}