import java.util.Scanner;

public class FakultetProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Les inn heltall
        System.out.print( "Skriv inn et heltall n>0: ");
        int n = sc.nextInt();
        
        //Sjekk om n er gyldig
        if (n <= 0) {
            System.out.println (" Ugyldig verdi! n må være større enn n");
        } else {
            long fakultet = 1;
            
            //Beregn n! ved å multiplisere alle tall fra 1 til n
            for (int i = 1; i <= n; i++) {
                fakultet *= i;
            }
            
            //Skriver ut resultat
            System.out.println (n + "! = " + fakultet);
        }
        
        // Lukker skanneren
        sc.close();
    }
}
        