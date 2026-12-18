package mediatheque.model;

public class Enseignant extends Adherent {
    private String departement;

    public Enseignant(int id, String nom, String prenom, String email, String departement) {
        super(id, nom, prenom, email);
        setDepartement(departement);
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        if (departement == null || departement.trim().isEmpty()) {
            throw new IllegalArgumentException("Le departement ne peut pas etre vide.");
        }
        this.departement = departement.trim();
    }

    @Override
    public void afficherDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Enseignant [" + super.toString() + " | Departement: " + departement + "]";
    }
}