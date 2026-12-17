package classeMetier;


public class StatistiquesVente {

    private int idVente;
    private String libelleVente;
    private int nombreArticles;
    private double montantTotal;

    public StatistiquesVente() {
    }

    public StatistiquesVente(int idVente, String libelleVente,
                            int nombreArticles, double montantTotal) {
        this.idVente = idVente;
        this.libelleVente = libelleVente;
        this.nombreArticles = nombreArticles;
        this.montantTotal = montantTotal;
    }

    public int getIdVente() {
        return idVente;
    }

    public void setIdVente(int idVente) {
        this.idVente = idVente;
    }

    public String getLibelleVente() {
        return libelleVente;
    }

    public void setLibelleVente(String libelleVente) {
        this.libelleVente = libelleVente;
    }

    public int getNombreArticles() {
        return nombreArticles;
    }

    public void setNombreArticles(int nombreArticles) {
        this.nombreArticles = nombreArticles;
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }
}