public class Livre {

    private String titre;
    private String auteur;
    private int nombrePages;
    public Livre(String titre, String auteur, int nombrePages) {
        this.titre = titre;
        this.auteur = auteur;
        setNombrePages(nombrePages);
    }
    public String getTitre() {
        return titre;
    }
    public String getAuteur() {
        return auteur;
    }
    public int getNombrePages() {
        return nombrePages;
    }
    public void setNombrePages(int nombrePages) {
        if (nombrePages > 0) {
            this.nombrePages = nombrePages;
        }
    }

    public void afficherInformations() {
        System.out.println("Titre : " + titre);
        System.out.println("Auteur : " + auteur);
        System.out.println("Nombre de pages : " + nombrePages);
    }
}

