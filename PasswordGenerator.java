import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {

    // Characters used for password generation
    static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    static final String DIGITS = "0123456789";
    static final String SYMBOLS = "!@#$%^&*()-_=+<>?";

    static final String ALL_CHARS = UPPER + LOWER + DIGITS + SYMBOLS;

    // 1. Generate Password
    public static String generatePassword(int length) {
        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            password.append(ALL_CHARS.charAt(random.nextInt(ALL_CHARS.length())));
        }
        return password.toString();
    }

    // 2. Check Password Strength
    public static String checkStrength(String password) {
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSymbol = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else hasSymbol = true;
        }

        if (password.length() >= 8 && hasUpper && hasLower && hasDigit && hasSymbol)
            return "STRONG 💪";
        else if (password.length() >= 6)
            return "MEDIUM 🙂";
        else
            return "WEAK ⚠️";
    }

    // 3. Display Useful Information
    public static void displayInfo() {
        System.out.println("\n🔎 Password Tips:");
        System.out.println("- Use at least 8 characters");
        System.out.println("- Include uppercase & lowercase letters");
        System.out.println("- Add numbers and special symbols");
        System.out.println("- Avoid common words or personal info\n");
    }

    // Main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        String password = generatePassword(length);

        System.out.println("\nGenerated Password: " + password);
        System.out.println("Password Strength: " + checkStrength(password));

        displayInfo();

        sc.close();
    }
    }
