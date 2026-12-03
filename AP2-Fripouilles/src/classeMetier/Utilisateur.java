package classeMetier;

public class Utilisateur {
	//Attributs
	private int idUtilisateur;
	private String nom;
	private String prenom;
	private String login;
	private String mdp;
	private Role role;
	
	//Constructeur
	/**
	 * donc la je vais faire un constructeur par défaut et un autre ou j'initialise tout
	 */
	public Utilisateur() {
		//par defaut
	}
	
	public Utilisateur(int unIdUtilisateur, String unNom, String unPrenom, String unLogin, String unMdp) {
		this.idUtilisateur = unIdUtilisateur;
		this.nom = unNom;
		this.prenom = unPrenom;
		this.login =  unLogin;
		this.mdp = unMdp;
	}
	//Méthodes
	/**
	 * je vais faire des Get et Set pour recup l'info et ou la modifier
	 */
	 public String getNom() {
	        return this.nom;
	    }
	 
	 public void setNom(String unNom) {
	        this.nom = unNom;
	    }
	 
	 
	 public String getPrenom() {
		 return this.prenom;
	 }
	 
	 public void setPrenom(String unPrenom) {
		 this.prenom = unPrenom ;
	 }
	
	 
	 public String getLogin() {
		 return this.login;
	 }
	 
	 public void setMdp(String unMdp) {
		 this.mdp = unMdp;
	 }
}
