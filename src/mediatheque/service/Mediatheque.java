package mediatheque.service;

import java.util.ArrayList;
import java.util.List;
import mediatheque.model.Adherent;
import mediatheque.model.Document;
import mediatheque.model.Empruntable;
import mediatheque.model.Livre;
import mediatheque.model.Revue;

public class Mediatheque {

    private static String nomMediatheque = "Mediatheque USTHB";
    private final List<Document> documents;
    private final List<Adherent> adherents;

    public Mediatheque() {
        this.documents = new ArrayList<>();
        this.adherents = new ArrayList<>();
    }

    public static void afficherNomMediatheque() {
        System.out.println("Media Library: " + nomMediatheque);
    }

    public boolean ajouterDocument(Document document) {
        if (document == null || documentExiste(document.getCode())) {
            return false;
        }
        documents.add(document);
        document.ajouterOperation("Ajoute a la mediatheque");
        return true;
    }

    public boolean ajouterAdherent(Adherent adherent) {
        if (adherent == null || rechercherAdherent(adherent.getId()) != null) {
            return false;
        }
        adherents.add(adherent);
        return true;
    }

    public boolean documentExiste(int code) {
        return rechercherDocument(code) != null;
    }

    // Method Overloading vs. Overriding:
    // - Overloading (below): multiple methods with the SAME name in the SAME class
    //   but different parameter lists (code, title, title + year). Resolved at compile time.
    // - Overriding: a subclass redefines a method inherited from its parent class
    //   with the EXACT same signature (e.g., afficherDetails() in Livre and Revue).
    //   Resolved at runtime (polymorphism).
    public Document rechercherDocument(int code) {
        for (Document doc : documents) {
            if (doc.getCode() == code) {
                return doc;
            }
        }
        return null;
    }

    public Document rechercherDocument(String titre) {
        if (titre == null) {
            return null;
        }
        for (Document doc : documents) {
            if (doc.getTitre().equalsIgnoreCase(titre.trim())) {
                return doc;
            }
        }
        return null;
    }

    public Document rechercherDocument(String titre, int annee) {
        if (titre == null) {
            return null;
        }
        for (Document doc : documents) {
            if (doc.getTitre().equalsIgnoreCase(titre.trim()) && doc.getAnneePublication() == annee) {
                return doc;
            }
        }
        return null;
    }

    public Adherent rechercherAdherent(int id) {
        for (Adherent adherent : adherents) {
            if (adherent.getId() == id) {
                return adherent;
            }
        }
        return null;
    }

    public boolean supprimerDocument(int code) {
        Document doc = rechercherDocument(code);
        if (doc == null) {
            return false;
        }
        doc.ajouterOperation("Supprime de la mediatheque");
        return documents.remove(doc);
    }

    public boolean peutEtreEmprunte(Empruntable objet) {
        return objet != null && objet.estDisponible();
    }

    public boolean emprunterDocument(int code, int idAdherent, int nombreJours) {
        Document doc = rechercherDocument(code);
        Adherent adherent = rechercherAdherent(idAdherent);

        if (doc == null || adherent == null) {
            System.out.println("Document or member not found.");
            return false;
        }
        if (!RegleEmprunt.dureeValide(nombreJours)) {
            return false;
        }
        // Empruntable reference used to manipulate the document.
        Empruntable empruntable = doc;
        if (!RegleEmprunt.peutEmprunter(adherent, empruntable) || !peutEtreEmprunte(empruntable)) {
            return false;
        }
        if (empruntable.emprunter()) {
            doc.ajouterOperation("Emprunte par " + adherent.getPrenom() + " " + adherent.getNom()
                    + " (id " + adherent.getId() + ") pour " + nombreJours + " jour(s)");
            return true;
        }
        return false;
    }

    public boolean retournerDocument(int code) {
        Document doc = rechercherDocument(code);
        if (doc == null) {
            System.out.println("Document not found.");
            return false;
        }
        Empruntable empruntable = doc;
        if (empruntable.retourner()) {
            doc.ajouterOperation("Retourne a la mediatheque");
            return true;
        }
        System.out.println("Document is already available.");
        return false;
    }

    // Local inner class inside a method:
    // - Scope: Verification only exists inside verifierDisponibilite() and cannot be used outside.
    // - Variable access: It can only access local variables of the enclosing method that are
    //   declared 'final' or are 'effectively final' (never modified after initialization).
    public boolean verifierDisponibilite(int code) {
        final Document doc = rechercherDocument(code);

        class Verification {
            boolean estDisponible() {
                if (doc == null) {
                    System.out.println("Verification: Document with code " + code + " does not exist.");
                    return false;
                }
                if (doc.estDisponible()) {
                    System.out.println("Verification: '" + doc.getTitre() + "' is available.");
                    return true;
                } else {
                    System.out.println("Verification: '" + doc.getTitre() + "' is currently borrowed.");
                    return false;
                }
            }
        }

        Verification verification = new Verification();
        return verification.estDisponible();
    }

    public void afficherDocuments() {
        if (documents.isEmpty()) {
            System.out.println("No documents registered in the media library.");
            return;
        }
        // Polymorphism:
        // The list holds references of type Document, but at runtime Java calls
        // the overridden afficherDetails() method of the ACTUAL object (Livre or Revue).
        for (Document doc : documents) {
            doc.afficherDetails();
            System.out.println("----------------------------");
        }
    }

    public void afficherAdherents() {
        if (adherents.isEmpty()) {
            System.out.println("No members registered in the media library.");
            return;
        }
        for (Adherent adherent : adherents) {
            System.out.println(adherent.toString());
        }
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public List<Adherent> getAdherents() {
        return adherents;
    }

    // Non-static inner class vs. Static nested class:
    // - Non-static inner class (e.g., Historique in Document): requires an instance of the
    //   outer class to exist and can directly access all outer fields (even private ones).
    // - Static nested class (Statistiques below): does NOT need an instance of Mediatheque
    //   to be created (new Mediatheque.Statistiques(...)). It cannot directly access
    //   non-static fields, so we pass the lists to its constructor.
    public static class Statistiques {
        private final List<Document> documents;
        private final List<Adherent> adherents;

        public Statistiques(List<Document> documents, List<Adherent> adherents) {
            this.documents = documents;
            this.adherents = adherents;
        }

        public void afficherTotalDocuments() {
            System.out.println("Total documents: " + documents.size());
        }

        public void afficherNombreLivres() {
            int count = 0;
            for (Document doc : documents) {
                if (doc instanceof Livre) {
                    count++;
                }
            }
            System.out.println("Total books: " + count);
        }

        public void afficherNombreRevues() {
            int count = 0;
            for (Document doc : documents) {
                if (doc instanceof Revue) {
                    count++;
                }
            }
            System.out.println("Total journals: " + count);
        }

        public void afficherTotalAdherents() {
            System.out.println("Total members: " + adherents.size());
        }
    }
}





