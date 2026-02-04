import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a natural number:");
        long nNumber = scanner.nextLong();

        if (nNumber < 1) {
            System.out.println("This number is not natural!");
            return;
        }

        // Parity
        if (nNumber % 2 == 0) {
            System.out.println("This number is Even.");
        } else {
            System.out.println("This number is Odd.");
        }

        // Buzz logic
        boolean isDivBy7 = (nNumber % 7 == 0);
        boolean endsWith7 = (nNumber % 10 == 7);

        if (isDivBy7 || endsWith7) {
            System.out.println("It is a Buzz number.");
            System.out.println("Explanation:");

            if (isDivBy7 && endsWith7) {
                System.out.println(nNumber + " is divisible by 7 and ends with 7.");
            } else if (isDivBy7) {
                System.out.println(nNumber + " is divisible by 7.");
            } else {
                System.out.println(nNumber + " ends with 7.");
            }
        } else {
            System.out.println("It is not a Buzz number.");
            System.out.println("Explanation:");
            System.out.println(nNumber + " is neither divisible by 7 nor does it end with 7.");
        }
    }
}
