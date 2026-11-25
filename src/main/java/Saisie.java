import java.util.InputMismatchException;
import java.util.Scanner;

public class Saisie {
    public static int lireEntier(Scanner clavier, String question) {
        int nombre = 0;
        boolean valide = false;

        while (!valide) {
          try {
            System.out.print(question);
            nombre = clavier.nextInt();
            valide = true;
          } catch (InputMismatchException e) {
            System.out.println("Erreur : veuillez saisir un nombre entier.");
            clavier.next();
          } 
        }
        return nombre;
    }
     public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        int age = Saisie.lireEntier(clavier, "Votre âge : ");
        System.out.println("Vous avez " + age + " ans.");

        clavier.close();
    }
}
