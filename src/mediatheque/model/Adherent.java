package mediatheque.model;

/*
 * Encapsulation and access modifiers:
 * - Encapsulation means hiding the internal data of an object (private attributes) and giving
 *   access to it only through public get/set methods, where values can be validated.
 * - private   : visible only inside the class itself (id, nom, prenom, email).
 * - protected : visible in the class, its subclasses and its package (infosCommunes()).
 * - public    : visible everywhere (constructors, getters, setters, afficherDetails()).
 * - (default) : visible only inside the same package.
 */
public abstract class Adherent {
    private final int id;
    private String nom;
    private String prenom;
    private String email;

    public Adherent(int id, String nom, String prenom, String email) {
        this.id = id;
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas etre vide.");
        }
        this.nom = nom.trim();
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        if (prenom == null || prenom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prenom ne peut pas etre vide.");
        }
        this.prenom = prenom.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide (il doit contenir @).");
        }
        this.email = email.trim();
    }

    // final method: it cannot be overridden by Etudiant or Enseignant.
    public final void afficherType() {
        System.out.println("Ceci est un adherent.");
    }

    protected String infosCommunes() {
        return "ID: " + id + " | Nom: " + nom + " | Prenom: " + prenom + " | Email: " + email;
    }

    public abstract void afficherDetails();

    /* role of toString():
       - Returns a String representation of an object (called automatically by System.out.println()).
       - Default behavior (from Object): returns the class name + "@" + memory hash code
         (e.g., mediatheque.model.Livre@5ca881b5), which is not readable for users.
       - We override it to display useful, readable details about the object's attributes.
     */
    @Override
    public String toString() {
        return infosCommunes();
    }
}
