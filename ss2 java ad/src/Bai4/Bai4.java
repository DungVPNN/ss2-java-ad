package Bai4;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Bai4 {
    public static void main(String[] args) {

        List<User> users = new ArrayList<>();
        users.add(new User("An"));
        users.add(new User("Binh"));
        users.add(new User("Cuong"));
        Function<User, String> getUsername = User::getUsername;

        users.stream()
                .map(getUsername)
                .forEach(System.out::println);

        Consumer<String> print = System.out::println;

        print.accept("Hello Java");

        Supplier<User> createUser = User::new;

        User u = createUser.get();
        System.out.println(u.getUsername());
    }
}