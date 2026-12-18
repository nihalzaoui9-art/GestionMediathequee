package mediatheque.model;

public class Etudiant extends Adherent {

    private String niveau;

    public Etudiant(int id, String nom, String prenom, String email, String niveau) {
        super(id, nom, prenom, email);
        setNiveau(niveau);
    }

    /*
     * Observation: when we try to override afficherType() here, Java gives the error:
     * "'afficherType()' cannot override 'afficherType()' in 'mediatheque.model.Adherent';
     * overridden method is final". It is commented out so the project compiles.
     *
     * @Override
     * public void afficherType() {
     *     System.out.println("Ceci est un etudiant.");
     * }
     */

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        if (niveau == null || niveau.trim().isEmpty()) {
            throw new IllegalArgumentException("Le niveau ne peut pas etre vide.");
        }
        this.niveau = niveau.trim();
    }

    @Override
    public void afficherDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Etudiant [" + super.toString() + " | Niveau: " + niveau + "]";
    }
}
