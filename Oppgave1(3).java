import java.util.Scanner;

public class Oppgave1 {
     public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);
         System.out.println("Skriv inn din inntekt:");
         int lønn =scanner.nextInt();
         
        if (lønn <= 217400) {
            System.out.println("Ingen skatt.");
            System.out.println("Utbetalt:" + lønn);
        
        } else if (lønn <= 306050) {
            System.out.println("Din skatt er på 1,7%");
            System.out.println("Du må betale: " + lønn * 0.017 + "kr i skatt.");
        }else if (lønn <= 697150) {
            System.out.println("Din skatt er på 4,0%");
            System.out.println("Du må betale: " + lønn * 0.04 + "kr i skatt.");
        }else if (lønn <= 942400) {
            System.out.println("Din skatt er på 13,7%");
            System.out.println("Du må betale: " + lønn * 0.137 + "kr i skatt.");
        }else if (lønn <= 1410750) {
            System.out.println("Din skatt er på 16,7%");
            System.out.println("Du må betale: " + lønn * 0.167 + "kr i skatt.");
        }else if (lønn>=1410751) {
            System.out.println("Din skatt er på 17,7%");
            System.out.println("Du må betale: " + lønn * 0.177 + "kr i skatt.");
        }
         
         
         
       }
     }