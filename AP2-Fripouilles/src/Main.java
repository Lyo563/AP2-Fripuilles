import classeMetier.Utilisateur;
import modele.Modele;
import vue.FenetrePrincipale;

public class Main {
	

	public static void main(String[] args) {
	    // 1. Ouvrir la connexion à la base fripouilles
	    Modele.connectionBdd();
/**
	    // 2. Tester avec un utilisateur existant dans la table utilisateur
	    boolean ok = Modele.verifierConnexion("maire1", "1234");
	    System.out.println("Résultat connexion : " + ok);

	    // 3. Tester avec un mauvais identifiant
	    boolean ko = Modele.verifierConnexion("inconnu", "mauvais_mdp");
	    
	    System.out.println("Résultat mauvais identifiant : " + ko);
	   
	        Utilisateur u = Modele.connexionUtilisateur("secretaire1", "1234");
	        if (u != null) {
	            System.out.println("Connecté : " + u.getPrenom() + " " + u.getNom() + " (" + u.getRole() + ")");
	        } else {
	            System.out.println("Identifiants incorrects ou compte inactif.");
	        }
	        **/
	    FenetrePrincipale fenetrePrincipale = new FenetrePrincipale();
	    }
	}

    
