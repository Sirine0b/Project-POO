public class Mediatheque {
  
    private static String nomMediatheque = "Mediatheque USTHB";
    private Document[] documents;
    private int nombreDocuments;
    public Mediatheque() {
        documents = new Document[100];
        nombreDocuments = 0;
    }

    public static void afficherNomMediatheque() {
        System.out.println("Nom : " + nomMediatheque);
    }
    public void ajouterDocument(Document document) {
        if (document != null && nombreDocuments < documents.length) {
            documents[nombreDocuments] = document;
            nombreDocuments++;
        }
    }

    public Document rechercherDocument(int code) {
        for (int i = 0; i < nombreDocuments; i++) {
            if (documents[i].getCode() == code) {
                return documents[i];
            }
        }
        return null;
    }
    public Document rechercherDocument(String titre) {
        for (int i = 0; i < nombreDocuments; i++) {
            if (documents[i].getTitre().equalsIgnoreCase(titre)) {
                return documents[i];
            }
        }
        return null;
    }
    public Document rechercherDocument(String titre, int annee) {
        for (int i = 0; i < nombreDocuments; i++) {
            if (documents[i].getTitre().equalsIgnoreCase(titre) && documents[i].getAnneePublication() == annee) {
                return documents[i];
            }
        }
        return null;
    }
  
    public void afficherDocuments() {
        for (int i = 0; i < nombreDocuments; i++) {
            documents[i].afficherInformations();
            System.out.println("-------------------");
        }
    }
}

/*
La surcharge (overloading) C'est le fait d'avoir plusieurs méthodes portant le même nom
mais avec des paramètres différents.
Différence entre overloading et overriding :
Overloading : même nom, paramètres différents.
Overriding : une classe fille redéfinit une méthode héritée.
*/

