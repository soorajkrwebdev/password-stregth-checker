import java.util.Scanner;

public class PasswordStrength {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        boolean up = false, low = false, digit = false, special = false;

        for (char ch : pass.toCharArray()) {
            if (Character.isUpperCase(ch)) up = true;
            else if (Character.isLowerCase(ch)) low = true;
            else if (Character.isDigit(ch)) digit = true;
            else special = true;
        }

        if (pass.length() >= 8 && up && low && digit && special)
            System.out.println("Strong Password");
        else if (pass.length() >= 6 && (up || low) && digit)
            System.out.println("Medium Password");
        else
            System.out.println("Weak Password");

        sc.close();
    }
}

