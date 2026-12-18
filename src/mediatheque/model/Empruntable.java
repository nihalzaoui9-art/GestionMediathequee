package mediatheque.model;

public interface Empruntable {
        boolean emprunter(); // false if already borrowed
        boolean retourner(); // false if already available
        boolean estDisponible();

}
