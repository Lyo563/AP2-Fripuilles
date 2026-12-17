package Controleur;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modele.Modele;
import classeMetier.StatistiquesVente;
import vue.FenetrePrincipale;

/**
 * Contrôleur chargé de récupérer et d'afficher les statistiques d'une vente
 * (nombre d'articles et montant total) dans la fenêtre principale.
 */
public class ControleurStatistiques implements ActionListener {

    // Référence vers la fenêtre principale (JFrame) contenant les panneaux et labels
    private FenetrePrincipale vue;

    /**
     * Constructeur du contrôleur des statistiques.
     * @param vue fenêtre principale de l'application
     */
    public ControleurStatistiques(FenetrePrincipale vue) {
        this.vue = vue;
    }

    /**
     * Déclenché lors du clic sur le bouton d'affichage des statistiques
     * (ou lors de la sélection d'une vente si branché sur la liste).
     * @param e événement déclenché par Swing
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. Récupération de l'identifiant de la vente choisie dans la vue
        int idVente = vue.getIdVenteSelectionnee();

        if (idVente <= 0) {
            vue.afficherMessageStatistiques("Veuillez sélectionner une vente pour consulter ses statistiques.");
            return;
        }

        // 2. Appel au modèle pour calculer le nombre d'articles et le montant total
        StatistiquesVente stats = Modele.getStatistiquesVente(idVente);

        // 3. Mise à jour des labels dédiés dans la vue (sans boîte de dialogue)
        if (stats != null) {
            vue.afficherStatistiquesVente(
                stats.getLibelleVente(),
                stats.getNombreArticles(),
                stats.getMontantTotal()
            );
            vue.afficherMessageStatistiques("Statistiques mises à jour.");
        } else {
            vue.afficherMessageStatistiques("Impossible de récupérer les statistiques de cette vente.");
        }
    }
}
