package classeMetier;
import java.util.Date;

public class Article {

	private int idArticle;
	private String libelle;
	private String taille;
	private String etatVetement;
	private Date dateEnregistrement;
	private Ventes laVente;
	private Categorie categorie;
	private Vente vente;
	

	//Date firstDate = new Date();

	//methodes
	
		public void Article(int unIdArticle, String unLibelle, String uneTaille, String unEtatVetement, Ventes laVente ) {
			this.idArticle = unIdArticle;
			this.libelle = unLibelle;
			this.taille = uneTaille;
			this.etatVetement = unEtatVetement;
			this.laVente =
		}
		public void Article(Article unNouveauArticle) {
			laVente.ajouterArticle().add(unNouveauArticle);
		}
	}
}
