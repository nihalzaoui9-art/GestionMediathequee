package mediatheque.application;

import mediatheque.model.Document;
import mediatheque.model.Enseignant;
import mediatheque.model.Etudiant;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.service.Mediatheque;
import mediatheque.util.Saisie;

public class
ApplicationMediatheque {

    public static void main(String[] args) {
        afficherEcranAccueil();

        Mediatheque mediatheque = new Mediatheque();
        Mediatheque.afficherNomMediatheque();

        int choix;
        do {
            afficherMenu();
            choix = Saisie.lireEntier("Enter your choice (1-10): ");

            switch (choix) {
                case 1 -> ajouterLivre(mediatheque);
                case 2 -> ajouterRevue(mediatheque);
                case 3 -> ajouterEtudiant(mediatheque);
                case 4 -> ajouterEnseignant(mediatheque);
                case 5 -> consulterDocuments(mediatheque);
                case 6 -> chercherDocument(mediatheque);
                case 7 -> emprunter(mediatheque);
                case 8 -> retourner(mediatheque);
                case 9 -> afficherStatistiques(mediatheque);
                case 10 -> System.out.println("Goodbye! Thank you for using Mediatheque USTHB.");
                default -> System.out.println("Invalid choice. Please enter a number between 1 and 10.");
            }
        } while (choix != 10);
    }

    private static void afficherEcranAccueil() {
        if (System.console() != null) {
            effacerEcran();
        }
        System.out.println("========================================================================");
        System.out.println("                    USTHB - FACULTE D'INFORMATIQUE                      ");
        System.out.println("            MODULE POO - PROJET : GESTION D'UNE MEDIATHEQUE             ");
        System.out.println("========================================================================");
        System.out.println();
        System.out.println(" Encadrant : Mme Julia Mejdoubi");
        System.out.println();
        System.out.println(" MEMBRES DU GROUPE :");
        System.out.println(" ----------------------------------------------------------------------");
        System.out.println("  Zaoui         | Nihal");
        System.out.println("  Nechem        | Abderrahmane");
        System.out.println(" ----------------------------------------------------------------------");
        System.out.println();
        Saisie.attendreEntree(" Appuyez sur Entree pour lancer l'application...");
    }

    private static void effacerEcran() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void afficherMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Add a book");
        System.out.println("2. Add a journal");
        System.out.println("3. Add a student");
        System.out.println("4. Add a teacher");
        System.out.println("5. Display all documents");
        System.out.println("6. Search for a document");
        System.out.println("7. Borrow a document");
        System.out.println("8. Return a document");
        System.out.println("9. Display statistics");
        System.out.println("10. Exit the application");
        System.out.println("==========================");
    }

    private static void ajouterLivre(Mediatheque mediatheque) {
        int code = Saisie.lireEntierPositif("Book code: ");
        String titre = Saisie.lireTexte("Title: ");
        int annee = Saisie.lireEntierPositif("Publication year: ");
        String auteur = Saisie.lireTexte("Author: ");
        int pages = Saisie.lireEntierPositif("Number of pages: ");

        try {
            Livre livre = new Livre(code, titre, annee, auteur, pages);
            if (mediatheque.ajouterDocument(livre)) {
                System.out.println("Book added successfully!");
            } else {
                System.out.println("Failed: a document with this code already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void ajouterRevue(Mediatheque mediatheque) {
        int code = Saisie.lireEntierPositif("Journal code: ");
        String titre = Saisie.lireTexte("Title: ");
        int annee = Saisie.lireEntierPositif("Publication year: ");
        int numero = Saisie.lireEntierPositif("Issue number: ");
        String periodicite = Saisie.lireTexte("Frequency (e.g., Monthly): ");

        try {
            Revue revue = new Revue(code, titre, annee, numero, periodicite);
            if (mediatheque.ajouterDocument(revue)) {
                System.out.println("Journal added successfully!");
            } else {
                System.out.println("Failed: a document with this code already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void ajouterEtudiant(Mediatheque mediatheque) {
        int id = Saisie.lireEntierPositif("Student ID: ");
        String nom = Saisie.lireTexte("Last name: ");
        String prenom = Saisie.lireTexte("First name: ");
        String email = Saisie.lireEmail("Email: ");
        String niveau = Saisie.lireTexte("Major/Program: ");

        try {
            Etudiant etudiant = new Etudiant(id, nom, prenom, email, niveau);
            if (mediatheque.ajouterAdherent(etudiant)) {
                System.out.println("Student added successfully!");
            } else {
                System.out.println("Failed: a member with this ID already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void ajouterEnseignant(Mediatheque mediatheque) {
        int id = Saisie.lireEntierPositif("Teacher ID: ");
        String nom = Saisie.lireTexte("Last name: ");
        String prenom = Saisie.lireTexte("First name: ");
        String email = Saisie.lireEmail("Email: ");
        String departement = Saisie.lireTexte("Department: ");

        try {
            Enseignant enseignant = new Enseignant(id, nom, prenom, email, departement);
            if (mediatheque.ajouterAdherent(enseignant)) {
                System.out.println("Teacher added successfully!");
            } else {
                System.out.println("Failed: a member with this ID already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void consulterDocuments(Mediatheque mediatheque) {
        // Anonymous inner class implementing ActionDocument:
        // Purpose: quickly define a one-time implementation of an interface without creating
        // a separate named class file.
        // Difference from a regular inner class: it has NO name, is declared and instantiated
        // in a single expression, and is meant for single/local use.
        ActionDocument actionConsultation = new ActionDocument() {
            @Override
            public void executer() {
                System.out.println("\n>>> Viewing all documents in the media library <<<");
            }
        };

        actionConsultation.executer();
        mediatheque.afficherDocuments();
    }

    private static void chercherDocument(Mediatheque mediatheque) {
        System.out.println("Search by: 1) Code  2) Title  3) Title & Year");
        int searchType = Saisie.lireEntier("Option: ");
        Document resultat = null;

        if (searchType == 1) {
            int code = Saisie.lireEntierPositif("Enter code: ");
            resultat = mediatheque.rechercherDocument(code);
        } else if (searchType == 2) {
            String titre = Saisie.lireTexte("Enter title: ");
            resultat = mediatheque.rechercherDocument(titre);
        } else if (searchType == 3) {
            String titre = Saisie.lireTexte("Enter title: ");
            int annee = Saisie.lireEntierPositif("Enter year: ");
            resultat = mediatheque.rechercherDocument(titre, annee);
        } else {
            System.out.println("Invalid search option.");
            return;
        }

        // Always check for null before accessing methods to avoid NullPointerException.
        if (resultat != null) {
            resultat.afficherDetails();
            Document.Historique historique = resultat.new Historique();
            historique.afficherHistorique();
        } else {
            System.out.println("No document found.");
        }
    }

    private static void emprunter(Mediatheque mediatheque) {
        int code = Saisie.lireEntierPositif("Document code to borrow: ");
        int idAdherent = Saisie.lireEntierPositif("Member ID: ");
        int jours = Saisie.lireEntierPositif("Borrowing duration (days): ");
        if (mediatheque.emprunterDocument(code, idAdherent, jours)) {
            System.out.println("Document borrowed successfully!");
        } else {
            System.out.println("Borrowing failed (check code, member ID, availability, or max duration).");
        }
    }

    private static void retourner(Mediatheque mediatheque) {
        int code = Saisie.lireEntierPositif("Document code to return: ");
        if (mediatheque.retournerDocument(code)) {
            System.out.println("Document returned successfully!");
        } else {
            System.out.println("Return failed (document not found or already available).");
        }
    }

    private static void afficherStatistiques(Mediatheque mediatheque) {
        // Static nested class instantiated without creating a new Mediatheque object.
        Mediatheque.Statistiques statistiques = new Mediatheque.Statistiques(
                mediatheque.getDocuments(),
                mediatheque.getAdherents()
        );
        statistiques.afficherTotalDocuments();
        statistiques.afficherNombreLivres();
        statistiques.afficherNombreRevues();
        statistiques.afficherTotalAdherents();
        // Static method of Document: called without creating any object.
        Document.afficherNombreDocuments();
        mediatheque.afficherAdherents();
    }
}