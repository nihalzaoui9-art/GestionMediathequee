package mediatheque.util;

import java.util.ArrayList;
import java.util.List;
import mediatheque.model.Adherent;
import mediatheque.model.Document;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.service.Mediatheque;

public class DemoMemoire {

    public static void main(String[] args) {
        // Difference between a null reference and an instantiated object:
        // - An instantiated object (like doc1) allocates memory on the heap and holds real data.
        // - A null reference points to nothing in memory; calling a method on it causes NullPointerException.

        Document doc1 = new Livre(101, "Clean Code", 2008, "Robert C. Martin", 464);
        Document doc2 = new Revue(102, "Science Magazine", 2024, 12, "Monthly");
        Document doc3 = new Livre(103, "Effective Java", 2018, "Joshua Bloch", 416);

        System.out.println("=== Before removing references ===");
        System.out.println(doc1);
        System.out.println(doc2);
        System.out.println(doc3);
        Document.afficherNombreDocuments();

        // equals(): two documents are equal when they have the same code.
        Document copie = new Livre(101, "Autre titre", 2020, "Autre auteur", 100);
        System.out.println("\ndoc1.equals(copie) (same code 101) : " + doc1.equals(copie));
        System.out.println("doc1.equals(doc3) (different codes) : " + doc1.equals(doc3));

        // Removing references to doc1 and doc2 makes those objects unreachable.
        doc1 = null;
        doc2 = null;

        System.out.println("\n=== After setting doc1 and doc2 to null ===");
        if (doc1 != null) {
            System.out.println(doc1);
        } else {
            System.out.println("doc1 is null (no longer referenced).");
        }

        if (doc2 != null) {
            System.out.println(doc2);
        } else {
            System.out.println("doc2 is null (no longer referenced).");
        }

        // doc3 is still reachable and usable.
        System.out.println("doc3 is still active: " + doc3);

        // Request the JVM to run the Garbage Collector.
        // Role of the Garbage Collector:
        // The GC automatically frees memory occupied by objects that are no longer referenced
        // by the program, preventing memory leaks. Calling System.gc() is only a request;
        // the JVM decides when to actually run it.
        System.gc();
        System.out.println("\nGarbage Collector requested via System.gc().");

        // Static nested class used WITHOUT creating any Mediatheque object.
        List<Document> documents = new ArrayList<>();
        documents.add(doc3);
        Mediatheque.Statistiques statistiques = new Mediatheque.Statistiques(documents, new ArrayList<Adherent>());
        System.out.println("\n=== Statistiques (no Mediatheque instance) ===");
        statistiques.afficherTotalDocuments();
        statistiques.afficherNombreLivres();
        statistiques.afficherNombreRevues();
        statistiques.afficherTotalAdherents();
    }
}
