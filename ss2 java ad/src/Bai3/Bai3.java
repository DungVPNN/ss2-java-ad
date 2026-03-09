package Bai3;
public class Bai3 {
    public static void main(String[] args) {

        Authenticatable user = () -> "123456";

        System.out.println(user.isAuthenticated());

        String encrypted = Authenticatable.encrypt("123456");
        System.out.println(encrypted);
    }
}