import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //stampa iniziale
        System.out.println("Welcome to Amazing Numbers!");
        System.out.println(" ");
        System.out.println("Supported requests:");
        System.out.println("- enter a natural number to know its properties;");
        System.out.println("- enter 0 to exit.");
        System.out.println(" ");
        boolean end=false;
        //inizio ciclo
        do {
            //dichiarazione varibili
            boolean bEven = false;
            boolean bOdd = false;
            boolean bBuzz = false;
            boolean bDuck = false;
            // boolean bPalindromic=false;

            System.out.print("Enter a request: ");
            long nNatural = scanner.nextLong();
            if(nNatural==0){
                end=true;
                System.out.println("Goodbye!");
                break;
            }

            //inizio stampa
            if (nNatural <0) {
                System.out.println("The first parameter should be a natural number or zero.");
                continue;
            }
            System.out.println("Properties of " + nNatural);
            //pari o dispari
            if (nNatural % 2 == 0) {
                bEven = true;
                System.out.println("        even: " + bEven);
                System.out.println("         odd: " + bOdd);
            } else {
                bOdd = true;
                System.out.println("        even: " + bEven);
                System.out.println("         odd: " + bOdd);
            }
            // numeri buzz
            boolean isDivBy7 = (nNatural % 7 == 0);
            boolean endsWith7 = (nNatural % 10 == 7);

            if (isDivBy7 || endsWith7) {
                bBuzz = true;
                System.out.println("        buzz: " + bBuzz);
            } else {
                System.out.println("        buzz: " + bBuzz);
            }
            //numeri duck
            //trasformo int to string
            String duck = String.valueOf(nNatural);
            if (duck.contains("0")) {
                bDuck = true;
                System.out.println("        duck: " + bDuck);
            } else {
                System.out.println("        duck: " + bDuck);
            }
            //numeri palindromi
            String s = String.valueOf(nNatural);
            String reversed = new StringBuilder(s).reverse().toString();
            boolean bPalindromic = s.equals(reversed);
            System.out.println("        palindromic: "+ bPalindromic);

        }while (!end);
    }
}