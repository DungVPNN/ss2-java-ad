package Bai3;
@FunctionalInterface
public interface Authenticatable {

    String getPassword(); // phương thức trừu tượng

    default boolean isAuthenticated() {
        return getPassword() != null && !getPassword().isEmpty();
    }

    static String encrypt(String rawPassword) {
        return "ENC_" + rawPassword;
    }
}