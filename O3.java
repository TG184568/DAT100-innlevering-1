import java.util.Scanner;

public class O3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        
        do {
            System.out.print("Skriv inn et positivt heltall: ");
            n = scanner.nextInt();
            
            if ( n <= 0) {
                System.out.println("Ugyldig, tallet må være større enn 0.\nPrøv igjen");
            }
        } while (n <= 0);
        
        int fakultet = 1;
        for (int i = 1; i <= n; i++) {
            fakultet *= i;
        }
        
        System.out.println(n + "! = " + fakultet);
        scanner.close();
    }
}