package z2;

import java.util.regex.*;

public class Validator {

    public static boolean isValidEmail(String email) {
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public static boolean isValidPassword(String password) {
        String regex = "^(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }

    public static void main(String[] args) {
        String email = "test@example.com";
        String password = "Haslo123!";

        System.out.println("Email OK: " + isValidEmail(email));
        System.out.println("Hasło OK: " + isValidPassword(password));
    }
}