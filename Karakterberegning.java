// Oppgave 2 a, b, c

import java.util.Scanner;

public class Karakterberegning {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Løkken kjører 10 ganger - en gang hver student
        for (int i = 1; i <= 10; i++) {
        int poengsum;
        
          // Les inn poengsum med kontroll
          while (true) {
              System.out.print ("Student" + i + " - Skriv inn poengsum (0-100): ");
              poengsum = sc.nextInt();
              
              if (poengsum >= 0 && poengsum <= 100) {
                  break; // gyldig poengsum – gå videre
              } else {
                  System.out.println ( "Ugyldig poengsum! Prøv igjen.");
              }
          }
            
        
        //Regn ut karakterer
        
        String karakter = "";
        if (poengsum >= 0 && poengsum < 40) {
            karakter = "F";
            
        } else if (poengsum >= 40 && poengsum < 50) {
            karakter = "E";
            
        } else if (poengsum >= 50 && poengsum < 60) {
            karakter = "D";
            
        } else if (poengsum >= 60 && poengsum < 80) {
            karakter = "C";
            
        } else if (poengsum >= 80 && poengsum < 90){
            karakter = "B";
            
        } else if (poengsum >= 90 && poengsum <= 100){
            karakter = "A";
            
        } else {
            karakter = " Ugyldig poengsum";
        }
            
        
        //Skriv ut resultat
        
        System.out.println ("-> Karakter" + karakter + "\n");
        }
        
        sc.close(); // Lukker scanneren etter bruk
    }
        
}
    