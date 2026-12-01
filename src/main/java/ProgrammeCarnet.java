import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class ProgrammeCarnet {

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        CarnetSante carnet = new CarnetSante(Path.of("carnet.csv"));
        carnet.charger();

        int choix;
        do {
            System.out.println();
            System.out.println("=== Carnet de santé ===");
            System.out.println("1. Afficher le carnet");
            System.out.println("2. Ajouter une entrée");
            System.out.println("0. Quitter");
            choix = Saisie.lireEntier(clavier, "Votre choix : ");

            switch (choix) {

                case 1:
                    carnet.afficher();
                    break;
                case 2:
                    int jour = Saisie.lireEntier(clavier, "Jour : ");
                    int mois = Saisie.lireEntier(clavier, "Mois : ");
                    int annee = Saisie.lireEntier(clavier, "Année : ");

                    LocalDate date;
                    try {
                        date = LocalDate.of(annee, mois, jour);
                    } catch (DateTimeException e) {
                        System.out.println("Erreur : cette date n'existe pas.");
                        break;
                    }

                    System.out.print("Type (vaccin, consultation...) : ");
                    String type = clavier.nextLine();
                    System.out.print("Description : ");
                    String description = clavier.nextLine();

                    EntreeCarnet entree = new EntreeCarnet(date, type, description);
                    carnet.ajouter(entree);
                    carnet.sauvegarder();
                    System.out.println("Entrée ajoutée.");
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide");
                    break;
            }

        } while (choix != 0);

        clavier.close();
    }
}