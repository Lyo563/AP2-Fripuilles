import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ventes {
    private int idVente;
    private String intitule;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    
    // Représente l'association  avec la classe Article
    private List<Article> articles;
//Constructor
    public Ventes(int idVente, String intitule, LocalDate dateDebut, LocalDate dateFin) {
        this.idVente = idVente;
        this.intitule = intitule;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.articles = new ArrayList<Article>(); // Initialisation de la liste
    }
    //accesseurs 
    public int getNbArticles() {
        return this.articles.size();
    }
	public int getIdVente() {
		return idVente;
	}
	public void setIdVente(int idVente) {
		this.idVente = idVente;
	}
	public LocalDate getDateDebut() {
		return dateDebut;
	}
	public void setDateDebut(LocalDate dateDebut) {
		this.dateDebut = dateDebut;
	}
	public LocalDate getDateFin() {
		return dateFin;
	}
	public void setDateFin(LocalDate dateFin) {
		this.dateFin = dateFin;
	}
	public String getIntitule() {
		return intitule;
	}
	public void setIntitule(String intitule) {
		this.intitule = intitule;
	}


//Method
    public void ajouterArticle(Article UnArticle) {
        this.articles.add(UnArticle);
    }

    public List<Article> getCatalogue() {
        return this.articles;
    }
    
	@Override
	public String toString() {
		return "Ventes [idVente=" + idVente + ", intitule=" + intitule + ", dateDebut=" + dateDebut + ", dateFin="
				+ dateFin + ", articles=" + articles + "]";
	}
    
}
   
