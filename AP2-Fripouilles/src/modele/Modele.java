package modele;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import classeMetier.Article;
import classeMetier.StatistiquesVente;
import classeMetier.Utilisateur;
import classeMetier.Vente;

public class Modele {
	    
	    // Attributs pour la gestion de la base de données
	    public static Connection connexion = null;
	    public static Statement st = null;
	    public static ResultSet rs = null;
	    public static String req = null;

	    /**
	     * Méthode pour établir la connexion avec la base de données MySQL
	     */
	    public static void connectionBdd() {
	        try {
	            // Chargement du driver JDBC
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            
	            // Connexion à la base TPlocasio 
	            connexion = DriverManager.getConnection(
	                "jdbc:mysql://172.16.203.104/fripouilles?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", 
	                "sio", 
	                "slam"
	            );
	            System.out.println("Connexion OK");
	            
	        } catch (ClassNotFoundException e) {
	            System.out.println("Erreur : Driver introuvable.");
	            e.printStackTrace();
	        } catch (SQLException e) {
	            System.out.println("Erreur : Échec de la connexion à la BDD.");
	            e.printStackTrace();
	        }
	    }

	    /**
	     * Méthode pour vérifier la connexion d'un utilisateur (via la table utilisateurs)
	     */
	    public static boolean verifierConnexion(String unLogin, String unMdp) {
	        boolean trouve = false;
	        try {
	            req = "SELECT COUNT(*) AS nb FROM utilisateur WHERE login = '" + unLogin
	                    + "' AND mot_de_passe_hash = '" + unMdp + "' AND actif = TRUE;";
	            st = connexion.createStatement();
	            rs = st.executeQuery(req);

	            if (rs.next()) {
	                int nbUtilisateur = rs.getInt("nb");
	                if (nbUtilisateur > 0) {
	                    trouve = true;
	                }
	            }

	            rs.close();
	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors de la vérification de l'utilisateur.");
	            e.printStackTrace();
	        }
	        return trouve;
	    }
	    //recuperer utilisateur connecte 
	    public static Utilisateur connexionUtilisateur(String unLogin, String unMdp) {
	        Utilisateur u = null;
	        try {
	            req = "SELECT * FROM utilisateur WHERE login = '" + unLogin
	                    + "' AND mot_de_passe_hash = '" + unMdp + "' AND actif = TRUE;";
	            st = connexion.createStatement();
	            rs = st.executeQuery(req);

	            if (rs.next()) {
	                u = new Utilisateur();
	                u.setIdUtilisateur(rs.getInt("id_utilisateur"));
	                u.setLogin(rs.getString("login"));
	                u.setMotDePasseHash(rs.getString("mot_de_passe_hash"));
	                u.setNom(rs.getString("nom"));
	                u.setPrenom(rs.getString("prenom"));
	                u.setRole(rs.getString("role"));
	                u.setActif(rs.getBoolean("actif"));

	                int createur = rs.getInt("id_createur");
	                if (!rs.wasNull()) {
	                    u.setIdCreateur(createur);
	                }
	            }

	            rs.close();
	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors de la connexion de l'utilisateur.");
	            e.printStackTrace();
	        }
	        return u;
	    }
	    //LISTE Vente
	    public static ArrayList<Vente> getLesVentes() {
	        ArrayList<Vente> liste = new ArrayList<>();
	        try {
	            req = "SELECT * FROM vente;";
	            st = connexion.createStatement();
	            rs = st.executeQuery(req);

	            while (rs.next()) {
	                Vente v = new Vente();
	                v.setIdVente(rs.getInt("id_vente"));
	                v.setLibelle(rs.getString("libelle"));
	                v.setDateVente(rs.getDate("date_vente"));
	                v.setDescription(rs.getString("description"));
	                v.setIdCreateur(rs.getInt("id_createur"));
	                liste.add(v);
	            }

	            rs.close();
	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors de la récupération des ventes.");
	            e.printStackTrace();
	        }
	        return liste;
	    }
	    //Cette méthode exécute un INSERT INTO vente avec  et renvoie true si l'insertion a réussi 
	    public static boolean ajouterVente(String libelle, String dateVente, String description, int idCreateur) {
	        boolean ok = false;
	        try {
	            req = "INSERT INTO vente (libelle, date_vente, description, id_createur) VALUES ('"
	                    + libelle + "', '" + dateVente + "', '" + description + "', " + idCreateur + ");";
	            st = connexion.createStatement();
	            int nbLignes = st.executeUpdate(req);
	            ok = (nbLignes > 0);

	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors de l'ajout d'une vente.");
	            e.printStackTrace();
	        }
	        return ok;
	    }
	    /**
	     * Récupère tous les articles rattachés à une vente donnée (le catalogue de la vente).
	     * @param idVente identifiant de la vente concernée
	     * @return la liste des articles associés à cette vente
	     */
	    public static ArrayList<Article> getLesArticlesParVente(int idVente) {
	        // Liste qui contiendra les articles trouvés en base
	        ArrayList<Article> liste = new ArrayList<>();

	        try {
	            // Requête SQL filtrée par id_vente pour ne récupérer que le catalogue de cette vente
	            req = "SELECT * FROM article WHERE id_vente = " + idVente + ";";
	            st = connexion.createStatement();
	            rs = st.executeQuery(req);

	            // Parcours de chaque ligne retournée par MySQL
	            while (rs.next()) {
	                Article a = new Article();
	                a.setIdArticle(rs.getInt("id_article"));
	                a.setLibelle(rs.getString("libelle"));
	                a.setCategorie(rs.getString("categorie"));
	                a.setTaille(rs.getString("taille"));
	                a.setEtat(rs.getString("etat"));
	                a.setPrix(rs.getDouble("prix"));
	                a.setIdVente(rs.getInt("id_vente"));
	                a.setIdBenevole(rs.getInt("id_benevole"));

	                // Ajout de l'article courant à la liste
	                liste.add(a);
	            }

	            // Fermeture des ressources JDBC
	            rs.close();
	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors de la récupération des articles de la vente.");
	            e.printStackTrace();
	        }

	        return liste;
	    }

	    /**
	     * Ajoute un nouvel article dans le catalogue d'une vente existante.
	     * @param libelle nom ou désignation de l'article
	     * @param categorie catégorie de l'article (ex: vêtements, jouets...)
	     * @param taille taille de l'article
	     * @param etat état de l'article (ex: bon état, neuf...)
	     * @param prix prix unitaire de l'article
	     * @param idVente identifiant de la vente à laquelle l'article est rattaché
	     * @param idBenevole identifiant du bénévole qui ajoute l'article
	     * @return true si l'insertion a bien été effectuée, false sinon
	     */
	    public static boolean ajouterArticle(String libelle, String categorie, String taille,
	                                         String etat, double prix, int idVente, int idBenevole) {
	        // Indicateur de réussite de l'insertion
	        boolean ok = false;

	        try {
	            // Requête d'insertion liant l'article à une vente (id_vente) et à un bénévole (id_benevole)
	            req = "INSERT INTO article (libelle, categorie, taille, etat, prix, id_vente, id_benevole) VALUES ('"
	                    + libelle + "', '" + categorie + "', '" + taille + "', '"
	                    + etat + "', " + prix + ", " + idVente + ", " + idBenevole + ");";
	            st = connexion.createStatement();

	            // executeUpdate retourne le nombre de lignes insérées
	            int nbLignes = st.executeUpdate(req);
	            ok = (nbLignes > 0);

	            // Fermeture du Statement
	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors de l'ajout d'un article.");
	            e.printStackTrace();
	        }

	        return ok;
	    }
	    /**
	     * Supprime un article du catalogue à partir de son identifiant.
	     * @param idArticle identifiant de l'article à supprimer
	     * @return true si la suppression a bien eu lieu, false sinon
	     */
	    public static boolean supprimerArticle(int idArticle) {
	        boolean ok = false;

	        try {
	            // Requête de suppression ciblée par la clé primaire id_article
	            req = "DELETE FROM article WHERE id_article = " + idArticle + ";";
	            st = connexion.createStatement();

	            int nbLignes = st.executeUpdate(req);
	            ok = (nbLignes > 0);

	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors de la suppression de l'article.");
	            e.printStackTrace();
	        }

	        return ok;
	    }
	    /**
	     * Calcule le nombre d'articles et le montant total pour une vente donnée.
	     * @param idVente identifiant de la vente
	     * @return un objet StatistiquesVente, ou null si la vente n'existe pas
	     */
	    public static StatistiquesVente getStatistiquesVente(int idVente) {
	        StatistiquesVente stats = null;

	        try {
	            // LEFT JOIN permet d'obtenir la vente même si son catalogue est vide (0 article, 0.0 €)
	            req = "SELECT v.id_vente, v.libelle, COUNT(a.id_article) AS nb_articles, "
	                    + "(SUM(a.prix), 0) AS montant_total "
	                    + "FROM vente v "
	                    + "LEFT JOIN article a ON v.id_vente = a.id_vente "
	                    + "WHERE v.id_vente = " + idVente + " "
	                    + "GROUP BY v.id_vente, v.libelle;";
	            st = connexion.createStatement();
	            rs = st.executeQuery(req);

	            if (rs.next()) {
	                stats = new StatistiquesVente();
	                stats.setIdVente(rs.getInt("id_vente"));
	                stats.setLibelleVente(rs.getString("libelle"));
	                stats.setNombreArticles(rs.getInt("nb_articles"));
	                stats.setMontantTotal(rs.getDouble("montant_total"));
	            }

	            rs.close();
	            st.close();
	        } catch (SQLException e) {
	            System.out.println("Erreur lors du calcul des statistiques de la vente.");
	            e.printStackTrace();
	        }

	        return stats;
	    }
}
