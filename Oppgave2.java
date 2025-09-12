import java.util.Scanner;

public class Oppgave2 {
     public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);
         int[] poengsummer = new int[10];
         
         
         for (int i = 0; i<10; i++){
             int poeng = 0;
             
             while (true) {
                 System.out.print("Skriv inn din poengsum " + (i + 1) + "(0-100): ");
                 
                 if (scanner.hasNextInt()) {
                     poeng = scanner.nextInt();
                     
                     if (poeng >= 0 && poeng <= 100) {
                         poengsummer[i] = poeng;
                         break;
                     }else {
                         System.out.println("Ugyldig poengsum. Må være mellom 0-100.");
                     }
                 }else {
                     System.out.println("Ugyldig input! Må skrive ett tall.");
                     scanner.next();
                 }
             }
             
             char karakter = finnKarakter(poeng);
             System.out.println("Poeng: " + poeng + " Karakter: " + karakter);
         }
         scanner.close();
     }

         public static char finnKarakter(int poeng) {
             
         
         if (poeng < 0 || poeng > 100) {
             return 'X';
             
         }else if (poeng <= 39) {
             return 'F';
         }else if (poeng <= 49) {
             return 'E';
         }else if (poeng <= 59) {
             return 'D';
         }else if (poeng <= 79) {
             return 'C';
         }else if (poeng <= 89) {
             return 'B';
         }else {
             return 'A';
         }
     
     }
}