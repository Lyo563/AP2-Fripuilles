package Controleur;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import classeMetier.Article;
import modele.Modele;
import vue.FenetrePrincipale;

/**
 * Contrôleur chargé de gérer le catalogue d'articles d'une vente :
 * - ajout d'un article rattaché à la vente sélectionnée et au bénévole connecté
 * - suppression d'un article sélectionné
 * - rechargement de la liste/tableau des articles de la vente
 */
public class ControleurArticle implements ActionListener {

    // Référence vers la fenêtre principale (JFrame) contenant les panneaux et composants
    private FenetrePrincipale vue;

    // Identifiant du bénévole (ou utilisateur) connecté qui saisit l'article
    private int idBenevole;

    /**
     * Constructeur du contrôleur d'article.
     * @param vue fenêtre principale de l'application
     * @param idBenevole identifiant de l'utilisateur connecté
     */
    public ControleurArticle(FenetrePrincipale vue, int idBenevole) {
        this.vue = vue;
        this.idBenevole = idBenevole;
    }

    /**
     * Déclenché lors d'un clic sur un bouton lié aux articles (ajout, suppression, actualisation).
     * @param e événement déclenché par Swing
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Récupération de l'identifiant de la vente sélectionnée (ex. via la JComboBox)
        int idVente = vue.getIdVenteSelectionnee();
        if (idVente <= 0) {
            vue.afficherMessageArticle("Veuillez d'abord sélectionner une vente.");
            return;
        }

        // Cas 1 : Ajout d'un nouvel article dans le catalogue de la vente
        if (e.getSource() == vue.getBtnAjouterArticle()) {
            String libelle = vue.getLibelleArticleSaisi();
            String categorie = vue.getCategorieArticleSaisie();
            String taille = vue.getTailleArticleSaisie();
            String etat = vue.getEtatArticleSaisi();
            String prixTexte = vue.getPrixArticleSaisi();

            if (libelle.isEmpty() || categorie.isEmpty() || prixTexte.isEmpty()) {
                vue.afficherMessageArticle("Veuillez renseigner le libellé, la catégorie et le prix.");
                return;
            }

            try {
                // Conversion du prix saisi (ex. "12.50" ou "12,50") en double
                double prix = Double.parseDouble(prixTexte.replace(',', '.'));
                if (prix < 0) {
                    vue.afficherMessageArticle("Le prix doit être positif ou nul.");
                    return;
                }

                // Insertion en base liée à idVente et idBenevole
                boolean ajoutOk = Modele.ajouterArticle(
                        libelle, categorie, taille, etat, prix, idVente, idBenevole
                );

                if (ajoutOk) {
                    vue.afficherMessageArticle("Article ajouté au catalogue : " + libelle);
                    vue.viderChampsArticle();
                    actualiserCatalogueVente(idVente);
                } else {
                    vue.afficherMessageArticle("Erreur lors de l'ajout de l'article.");
                }
            } catch (NumberFormatException ex) {
                // Erreur de saisie numérique affichée dans le JLabel de la vue
                vue.afficherMessageArticle("Format de prix invalide (exemple : 8.50).");
            }
        }

        // Cas 2 : Suppression d'un article sélectionné dans le tableau (JTable)
        else if (e.getSource() == vue.getBtnSupprimerArticle()) {
            int idArticle = vue.getIdArticleSelectionne();
            if (idArticle <= 0) {
                vue.afficherMessageArticle("Veuillez sélectionner un article à supprimer.");
                return;
            }

            boolean supprOk = Modele.supprimerArticle(idArticle);
            if (supprOk) {
                vue.afficherMessageArticle("Article supprimé du catalogue.");
                actualiserCatalogueVente(idVente);
            } else {
                vue.afficherMessageArticle("Erreur lors de la suppression de l'article.");
            }
        }
    }

    /**
     * Recharge tous les articles de la vente sélectionnée et met à jour l'affichage dans la vue.
     * @param idVente identifiant de la vente dont on affiche le catalogue
     */
    public void actualiserCatalogueVente(int idVente) {
        ArrayList<Article> articles = Modele.getLesArticlesParVente(idVente);
        vue.afficherArticlesVente(articles);
    }
}
