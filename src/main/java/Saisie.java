import java.util.Scanner;

public class Saisie {
  public static int lireEntier(Scanner clavier, String question) {
    while (true) {
      System.out.print(question);
      String saisie = clavier.nextLine();
      try {
        return Integer.parseInt(saisie.trim());
      } catch (NumberFormatException e) {
        System.out.println("Erreur : veuillez saisir un nombre entier.");
      }
    }
  }

  public static void main(String[] args) {
    Scanner clavier = new Scanner(System.in);

    int age = Saisie.lireEntier(clavier, "Votre âge : ");
    System.out.println("Vous avez " + age + " ans.");

    clavier.close();
  }
}
