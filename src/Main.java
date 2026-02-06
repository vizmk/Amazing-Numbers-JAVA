import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //dichiarazione varibili
        boolean bEven=false;
        boolean bOdd=false;
        boolean bBuzz=false;
        boolean bDuck=false;

        System.out.println("Enter a natural number:");
        int nNatural= scanner.nextInt();

        //inizio stampa
        if(nNatural<=0){
            System.out.println("this number is not natural!");
        }
        System.out.println("properties of "+nNatural);
        //pari o dispari
        if(nNatural%2==0){
            bEven=true;
            System.out.println("        even: "+bEven);
            System.out.println("         odd: "+bOdd);
        }else{
            bOdd=true;
            System.out.println("        even: "+bEven);
            System.out.println("         odd: "+bOdd);
        }
        // numeri buzz
        boolean isDivBy7 = (nNatural % 7 == 0);
        boolean endsWith7 = (nNatural % 10 == 7);

        if (isDivBy7 || endsWith7) {
            bBuzz=true;
            System.out.println("        buzz: "+bBuzz);
        }else{
            System.out.println("        buzz: "+bBuzz);
        }
        //numeri duck
        //trasformo int to string
        String duck=String.valueOf(nNatural);
        if(duck.contains("0") ){
            bDuck=true;
            System.out.println("        duck: "+bDuck);
        }else{
            System.out.println("        duck: "+bDuck);
        }
    }
}

