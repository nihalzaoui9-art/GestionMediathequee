package mediatheque.model;

public class Livre extends Document {
    private String auteur;
    private int nombrePages;

    public Livre(int code, String titre, int anneePublication, String auteur, int nombrePages) {
        super(code, titre, anneePublication);
        setAuteur(auteur);
        setNombrePages(nombrePages);
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        if (auteur == null || auteur.trim().isEmpty()) {
            throw new IllegalArgumentException("L'auteur ne peut pas etre vide.");
        }
        this.auteur = auteur.trim();
    }

    public int getNombrePages() {
        return nombrePages;
    }

    public void setNombrePages(int nombrePages) {
        if (nombrePages <= 0) {
            throw new IllegalArgumentException("Le nombre de pages doit etre positif.");
        }
        this.nombrePages = nombrePages;
    }

    /*
     * Trying to override final method getCode() from Document causes a compile error:
     * "'getCode()' cannot override 'getCode()' in 'mediatheque.model.Document'; overridden method is final".
     *
     * @Override
     * public int getCode() {
     *     return super.getCode();
     * }
     */

    // Polymorphism: called dynamically through a Document reference.
    @Override
    public void afficherDetails() {
        System.out.println("Livre [" + infosCommunes() + " | Auteur: " + auteur + " | Pages: " + nombrePages + "]");
    }

    @Override
    public String toString() {
        return "Livre [" + super.toString() + " | Auteur: " + auteur + " | Pages: " + nombrePages + "]";
    }
}