package classeMetier;


import java.sql.Date;

public class Vente {

    private int idVente;
    private String libelle;
    private Date dateVente;
    private String description;
    private int idCreateur;

    public Vente() {
    }

    public Vente(int idVente, String libelle, Date dateVente,
                 String description, int idCreateur) {
        this.idVente = idVente;
        this.libelle = libelle;
        this.dateVente = dateVente;
        this.description = description;
        this.idCreateur = idCreateur;
    }

    public int getIdVente() {
        return idVente;
    }

    public void setIdVente(int idVente) {
        this.idVente = idVente;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Date getDateVente() {
        return dateVente;
    }

    public void setDateVente(Date dateVente) {
        this.dateVente = dateVente;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getIdCreateur() {
        return idCreateur;
    }

    public void setIdCreateur(int idCreateur) {
        this.idCreateur = idCreateur;
    }
}
