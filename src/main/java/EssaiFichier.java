import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

public class EssaiFichier {

    public static void main(String[] args) {
        Path fichier = Path.of("essai.txt");
        try {
            List<String> lignes = List.of("Vaccin grippe", "Consultation généraliste", "Prise de sang");
            Files.write(fichier, lignes);
            System.out.println("Fichier enregistré.");
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture : " + e.getMessage());
        }

        try {
            List<String> lignesLues = Files.readAllLines(fichier);
            for (String ligne : lignesLues) {
                System.out.println(ligne);
            }

        } catch (NoSuchFileException e) {
            System.out.println("Le fichier " + e.getMessage() + " n'existe pas.");
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture : " + e.getMessage());

        }
    }
}