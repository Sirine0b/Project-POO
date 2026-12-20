public class Revue {

    private String titre;
    private int numero;
    private String periodicite;
    public Revue(String titre, int numero, String periodicite) {
        this.titre = titre;
        this.numero = numero;
        this.periodicite = periodicite;
    }
    public String getTitre() {
        return titre;
    }
    public int getNumero() {
        return numero;
    }
    public String getPeriodicite() {
        return periodicite;
    }
    public void setNumero(int numero) {
        if (numero > 0) {
            this.numero = numero;
        }
    }

    public void afficherInformations() {
        System.out.println("Titre : " + titre);
        System.out.println("Numero : " + numero);
        System.out.println("Periodicite : " + periodicite);
    }
}

