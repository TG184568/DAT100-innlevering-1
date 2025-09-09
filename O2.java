import java.util.Scanner;

public class O2 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        for(int i = 1; i <= 10; i++) {
            int poengsum;
            
            do {
                System.out.println("Skriv poengsum for student nr. " + i + ":");
            
                poengsum = scanner.nextInt();   
                
                if (poengsum < 0 || poengsum > 100) {
                    System.out.println("Ugyldig poengsum! Poengsum må være mellom 0 og 100.\n");
                }
            } while (poengsum < 0 || poengsum > 100);
            
            String karakter = poengTilKarakter(poengsum);
            
            System.out.println("Student nr. " + i + ":");
            System.out.println("Poengsum: " + poengsum);
            System.out.println("Karakter: " + karakter);
            System.out.println(); // Skriver ut tom linje for bedre lesbarhet
        }
        
    }
    
    public static String poengTilKarakter(int poengsum) {
        if(poengsum >= 90) {
            return "A";
        } else if (poengsum >= 80) {
            return "B";
        } else if (poengsum >= 60) {
            return "C";
        } else if (poengsum >= 50) {
            return "D";
        } else if (poengsum >= 40) {
            return "E";
        } else {
            return "F";
        }
    }
}