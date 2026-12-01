import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EntreeCarnet {
    private LocalDate date;
    private String type;
    private String description;

    public EntreeCarnet(LocalDate date, String type, String description) {
        this.date = date;
        this.type = type;
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public void afficher() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(date.format(format) + " - " + type + " : " + description);
    }

    public String versLigne() {
        return date + ";" + type + ";"+ description;
    }

    public static EntreeCarnet depuisLigne(String ligne) {
        String[] morceaux = ligne.split(";");
        LocalDate date = LocalDate.parse(morceaux[0]);
        String type = morceaux[1];
        String description = morceaux[2];

        return new EntreeCarnet(date, type, description);
    }

    public static void main(String[] args) {
    EntreeCarnet entree = new EntreeCarnet(LocalDate.of(2026, 10, 15), "Vaccin", "Grippe saisonnière");
    entree.afficher();

    String ligne = entree.versLigne();
    System.out.println(ligne);

    EntreeCarnet relue = EntreeCarnet.depuisLigne(ligne);
    relue.afficher();
}
}
