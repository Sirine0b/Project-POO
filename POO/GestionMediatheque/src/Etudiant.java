
public class Etudiant {

    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String specialite;
    public Etudiant(int id, String nom, String prenom, String email, String specialite) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.specialite = specialite;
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
    public String getSpecialite() {
        return specialite;
    }
    public void setSpecialite(String specialite) {
        if (specialite != null && !specialite.isEmpty()) {
            this.specialite = specialite;
        }
    }

    public void afficherInformations() {
        System.out.println("ID : " + id);
        System.out.println("Nom : " + nom);
        System.out.println("Prenom : " + prenom);
        System.out.println("Email : " + email);
        System.out.println("Specialite : " + specialite);
    }
}

