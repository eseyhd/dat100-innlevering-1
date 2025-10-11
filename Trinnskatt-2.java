// Oppgave 2 a, b, c

import java.util.Scanner;

public class Trinnskatt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Les inn poengsum
        System.out.print ("Skriv inn poengsum:");
        int poengsum = sc.nextInt();  // Leser inn poengsum fra tastatur;
        String karakter = "";
        
        //Regn ut karakterer 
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
            karakter = "ugyldig poengsum";
        }
            
        
        //Skriv ut resultat
        
        System.out.println ("Du fikk poengsum " + poengsum + " som gir karakteren " + karakter);
    }
        
}
    