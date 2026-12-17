package classeMetier;
import java.util.Date;

public class Article {

    private int idArticle;
    private String libelle;
    private String categorie;
    private String taille;
    private String etat;
    private double prix;
    private int idVente;
    private int idBenevole;

    public Article() {
    }

    public Article(int idArticle, String libelle, String categorie, String taille,
                   String etat, double prix, int idVente, int idBenevole) {
        this.idArticle = idArticle;
        this.libelle = libelle;
        this.categorie = categorie;
        this.taille = taille;
        this.etat = etat;
        this.prix = prix;
        this.idVente = idVente;
        this.idBenevole = idBenevole;
    }

    public int getIdArticle() {
        return idArticle;
    }

    public void setIdArticle(int idArticle) {
        this.idArticle = idArticle;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getTaille() {
        return taille;
    }

    public void setTaille(String taille) {
        this.taille = taille;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getIdVente() {
        return idVente;
    }

    public void setIdVente(int idVente) {
        this.idVente = idVente;
    }

    public int getIdBenevole() {
        return idBenevole;
    }

    public void setIdBenevole(int idBenevole) {
        this.idBenevole = idBenevole;
    }
}

