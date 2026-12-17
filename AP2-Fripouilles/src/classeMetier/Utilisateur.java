package classeMetier;
public class Utilisateur {

    private int idUtilisateur;
    private String login;
    private String motDePasseHash;
    private String nom;
    private String prenom;
    private String role;
    private boolean actif;
    private Integer idCreateur;

    public Utilisateur() {
    }

    public Utilisateur(int idUtilisateur, String login, String motDePasseHash,
                       String nom, String prenom, String role, boolean actif, Integer idCreateur) {
        this.idUtilisateur = idUtilisateur;
        this.login = login;
        this.motDePasseHash = motDePasseHash;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
        this.actif = actif;
        this.idCreateur = idCreateur;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasseHash() {
        return motDePasseHash;
    }

    public void setMotDePasseHash(String motDePasseHash) {
        this.motDePasseHash = motDePasseHash;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public Integer getIdCreateur() {
        return idCreateur;
    }

    public void setIdCreateur(Integer idCreateur) {
        this.idCreateur = idCreateur;
    }
}