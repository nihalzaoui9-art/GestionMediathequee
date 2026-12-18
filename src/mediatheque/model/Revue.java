package mediatheque.model;

public class Revue extends Document {
    private int numero;
    private String periodicite;

    public Revue(int code, String titre, int anneePublication, int numero, String periodicite) {
        super(code, titre, anneePublication);
        setNumero(numero);
        setPeriodicite(periodicite);
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Le numero de la revue doit etre positif.");
        }
        this.numero = numero;
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        if (periodicite == null || periodicite.trim().isEmpty()) {
            throw new IllegalArgumentException("La periodicite ne peut pas etre vide.");
        }
        this.periodicite = periodicite.trim();
    }

    @Override
    public void afficherDetails() {
        System.out.println("Revue [" + infosCommunes() + " | Numero: " + numero + " | Periodicite: " + periodicite + "]");
    }

    @Override
    public String toString() {
        return "Revue [" + super.toString() + " | Numero: " + numero + " | Periodicite: " + periodicite + "]";
    }
}