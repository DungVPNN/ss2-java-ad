import java.util.function.Predicate;
class User {
    String username;
    String role;

    User(String username, String role) {
        this.username = username;
        this.role = role;
    }
}

public class Bai1 {
    public static void main(String[] args) {
        User user = new User("tung", "ADMIN");

        Predicate<User> isAdmin = u -> u.role.equals("ADMIN");
        // Predicate dùng để kiểm tra một điều kiện và trả về true hoặc false

        boolean result = isAdmin.test(user);
        // test() của Predicate sẽ thực hiện kiểm tra điều kiện với đối tượng User

        System.out.println(result);
        // in ra true nếu user là ADMIN, ngược lại sẽ là false
    }
}