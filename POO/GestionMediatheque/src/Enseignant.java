
public class Enseignant {

    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String departement;
    public Enseignant(int id, String nom, String prenom, String email, String departement) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.departement = departement;
    }
    public int getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public String getEmail() {
        return email;
    }
    public String getDepartement() {
        return departement;
    }
    public void setDepartement(String departement) {
        if (departement != null && !departement.isEmpty()) {
            this.departement = departement;
        }
    }

    public void afficherInformations() {
        System.out.println("ID : " + id);
        System.out.println("Nom : " + nom);
        System.out.println("Prenom : " + prenom);
        System.out.println("Email : " + email);
        System.out.println("Departement : " + departement);
    }
}

