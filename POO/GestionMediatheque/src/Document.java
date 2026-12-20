
public class Document {
  
    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible;
  
    private static int nbDocuments = 0;

    public Document(int code, String titre) {
        this(code, titre, 0, true);
    }
    public Document(int code, String titre, int anneePublication) {
        this(code, titre, anneePublication, true);
    }
    public Document(int code, String titre, int anneePublication, boolean disponible) {
        this.code = code;
        this.titre = titre;
        this.anneePublication = anneePublication;
        this.disponible = disponible;
        //Incrémenter le compteur à chaque création
        nbDocuments++;
    }
    
    public int getCode() {
        return code;
    }
    public String getTitre() {
        return titre;
    }
    public int getAnneePublication() {
        return anneePublication;
    }

    public boolean isDisponible() {
        return disponible;
    }
    
    public void setTitre(String titre) {
        if (titre != null && !titre.isEmpty()) {
            this.titre = titre;
        }
    }
    public void setAnneePublication(int anneePublication) {
        if (anneePublication >= 0) {
            this.anneePublication = anneePublication;
        }
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
  
    public static void afficherNombreDocuments() {
        System.out.println("Nombre de documents : " + nbDocuments);
    }
  
    public final void afficherCode() {
        System.out.println("Code : " + code);
    }

    public void afficherInformations() {
        System.out.println("Code : " + code);
        System.out.println("Titre : " + titre);
        System.out.println("Annee : " + anneePublication);
        System.out.println("Disponible : " + disponible);
    }
}

/*
1.nbDocuments est static Parce qu'il est partagé par tous les objets Document.
2.afficherNombreDocuments() est static Pour l'appeler sans créer un objet :
   Document.afficherNombreDocuments();
3.code est final Pour empêcher sa modification après son initialisation.
4.Non,On redéfini pas afficherCode() dans une classe fille car une méthode final ne peut pas être override.
5. on utilise private Pour protéger les attributs et contrôler leur accès.
*/

