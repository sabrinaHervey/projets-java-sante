import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CarnetSante {
    private ArrayList<EntreeCarnet> entrees;
    private Path fichier;

    public CarnetSante(Path fichier) {
        this.fichier = fichier;
        this.entrees = new ArrayList<>();
    }

    public void ajouter(EntreeCarnet entree) {
        entrees.add(entree);
    }

    public void afficher() {
        for (EntreeCarnet entree : entrees) {
            entree.afficher();
        }
    }

    public void sauvegarder() {
        ArrayList<String> lignes = new ArrayList<>();
        for (EntreeCarnet entree : entrees) {
            lignes.add(entree.versLigne());
        }
        try {
            Files.write(fichier, lignes);
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    public void charger() {
        try {
            List<String> lignes = Files.readAllLines(fichier);
            for (String ligne : lignes) {
                entrees.add(EntreeCarnet.depuisLigne(ligne));
            }
        } catch (NoSuchFileException e) {
            // premier lancement : pas encore de fichier, le carnet reste vide
        } catch (IOException e) {
            System.out.println("Erreur lors du chargement : " + e.getMessage());
        }
    }
}
