import java.util.*;

// the franklin utilities
public class Utils {
    public static int isInt(Scanner input) {
        return isInt(input, false);
    }
    public static int isInt(Scanner input, boolean negativesAllowed) {
        while (true) {
            while (!input.hasNextInt()) {
                print("Type a number.");
                input.next();
            }
            int number = input.nextInt();

            if (negativesAllowed || number > 0) {
                return number;
            }
            print("Please type a positive number.");
        }
    }
    public static double isDouble(Scanner input) {
        return isDouble(input, false);
    }
    public static double isDouble(Scanner input, boolean negativesAllowed) {
        while (true) {
            while (!input.hasNextDouble()) {
                print("Type a number.");
                input.next();
            }
            double number = input.nextDouble();

            if (negativesAllowed || number > 0) {
                return number;
            }
            print("Please type a positive number.");
        }
    }
    public static boolean getBoolean(Scanner input) {
        while (!input.hasNextBoolean()) {
            print("Please type true or false.");
            input.next();
        }
        return input.nextBoolean();
    }
    public static void print(Object message) {
        System.out.println(message);
    }
}