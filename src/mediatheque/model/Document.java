package mediatheque.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
 * Abstract class:
 * Document is abstract because a generic "document" should not be instantiated
 * directly (only concrete subclasses like Livre and Revue make sense).
 * Trying `new Document(...)` causes a compile-time error:
 * "Document is abstract; cannot be instantiated".
 *
 * Class inheritance vs. interface implementation:
 * - Inheritance (`extends`): "is-a" relationship; shares attributes and code.
 * - Interface (`implements`): "can-do" contract; declares methods the class must implement.
 */
public abstract class Document implements Empruntable {
    private static int nbDocuments = 0;

    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible;
    private final List<String> operations;

    public Document(int code, String titre) {
        this(code, titre, 2026, true);
    }

    public Document(int code, String titre, int anneePublication) {
        this(code, titre, anneePublication, true);
    }

    public Document(int code, String titre, int anneePublication, boolean disponible) {
        this.code = code;
        setTitre(titre);
        setAnneePublication(anneePublication);
        this.disponible = disponible;
        this.operations = new ArrayList<>();
        nbDocuments++;
        ajouterOperation("Creation du document (code: " + code + ")");
    }

    // final method: cannot be overridden by subclasses (e.g., Livre or Revue).
    public final int getCode() {
        return code;
    }

    public String getTitre() {
        return titre;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setTitre(String titre) {
        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre ne peut pas etre vide.");
        }
        this.titre = titre.trim();
    }

    public void setAnneePublication(int anneePublication) {
        if (anneePublication < 1000 || anneePublication > 2027) {
            throw new IllegalArgumentException("Annee de publication invalide.");
        }
        this.anneePublication = anneePublication;
    }

    public static int getNbDocuments() {
        return nbDocuments;
    }

    public static void afficherNombreDocuments() {
        System.out.println("Nombre total de documents crees : " + nbDocuments);
    }

    public void ajouterOperation(String operation) {
        if (operation != null && !operation.trim().isEmpty()) {
            operations.add(operation);
        }
    }

    protected String infosCommunes() {
        return "Code: " + code
                + " | Titre: " + titre
                + " | Annee: " + anneePublication
                + " | Disponible: " + (disponible ? "Oui" : "Non");
    }

    public abstract void afficherDetails();

    @Override
    public boolean emprunter() {
        if (!disponible) {
            return false;
        }
        disponible = false;
        return true;
    }

    @Override
    public boolean retourner() {
        if (disponible) {
            return false;
        }
        disponible = true;
        return true;
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }

    /*
     * Role of toString() and equals() inherited from Object:
     * - toString(): returns a readable String representation instead of ClassName@hashCode.
     * - equals(): defines logical equality (same code) instead of memory reference comparison (==).
     */
    @Override
    public String toString() {
        return infosCommunes();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Document other = (Document) obj;
        return this.code == other.code;
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    /*
     * Non-static inner class Historique:
     * Tied to a specific Document instance, so it has direct access to private
     * attributes of the outer Document (like `code`, `titre`, and `operations`).
     */
    public class Historique {
        public void afficherHistorique() {
            System.out.println("Historique du document [" + code + " - " + titre + "] :");
            if (operations.isEmpty()) {
                System.out.println("  Aucune operation enregistree.");
                return;
            }
            for (String op : operations) {
                System.out.println("  - " + op);
            }
        }
    }
}