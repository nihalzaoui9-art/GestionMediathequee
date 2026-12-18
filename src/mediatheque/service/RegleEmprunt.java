package mediatheque.service;

import mediatheque.model.Adherent;
import mediatheque.model.Empruntable;


public final class RegleEmprunt {
    public static final int  DUREE_MAX_EMPRUNT = 15 ; // days

    // Private constructor: this utility class only contains static members.
    private RegleEmprunt() {
    }
    //what i observe when i try to create an inherited class from RegleEmprunt
    //i can't create this class because the parent class is declared as final so we can't inherit from it
   // so Java forbids any class from extending it , in java we can't inherit from final class

    public static boolean peutEmprunter(Adherent adherent, Empruntable objet) {
        if (adherent == null || objet == null) {
            System.out.println("Error: Member or object does not exist.");
            return false;
        }
        if (!objet.estDisponible()) {
            System.out.println("Error: This item is already borrowed.");
            return false;
        }
        return true;
    }
    public static boolean dureeValide(int nombreJours) {
        if (nombreJours <= 0 || nombreJours > DUREE_MAX_EMPRUNT) {
            System.out.println("Error: Borrowing duration must be between 1 and " + DUREE_MAX_EMPRUNT + " days.");
            return false;
        }
        return true;
    }
      // Benefits of making RegleEmprunt final:
     // nobody can inherit from it and change or bypass the borrowing rules.
    // everyone in the app follows the exact same rules and constants.
    // it makes it clear this class is complete and not meant to be extended.
}


