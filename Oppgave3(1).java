import java.util.Scanner;

public class Oppgave3 {
     public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);
         int n;
         
         while (true) {
             System.out.print("Skriv inn ett tall: ");
             if (scanner.hasNextInt()) {
                 n = scanner.nextInt();
                 if (n > 0) {
                     break;
                 
                }else {
                 System.out.println("Tallet må være større enn 0");
                 break;
                }
             }else { 
                 System.out.println("Ugyldig innput! Skriv ett tall");
                 scanner.next();
         }
    }
    scanner.close();
    
    long fakultet = 1;
    for (int i = 1; i <=n; i++) {
        fakultet *= i;
    }
    
    System.out.println(n + "! = !" + fakultet);
    }
         
}