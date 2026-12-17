package Controleur;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import modele.Modele;
import classeMetier.Vente;
import vue.FenetrePrincipale;

/**
 * Contrôleur chargé de gérer les actions liées aux ventes :
 * - ajout d'une nouvelle vente dans le catalogue global
 * - mise à jour de la liste des ventes affichées dans la vue
 */
public class ControleurVente implements ActionListener {

    // Référence vers la fenêtre principale (JFrame) contenant les panneaux et champs
    private FenetrePrincipale vue;

    // Identifiant de l'utilisateur connecté (ex. secrétaire) qui crée la vente
    private int idCreateur;

    /**
     * Constructeur du contrôleur de vente.
     * @param vue fenêtre principale de l'application
     * @param idCreateur identifiant de l'utilisateur connecté
     */
    public ControleurVente(FenetrePrincipale vue, int idCreateur) {
        this.vue = vue;
        this.idCreateur = idCreateur;
    }

    /**
     * Exécuté lors du clic sur le bouton d'ajout d'une vente.
     * @param e événement déclenché par Swing
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. Lecture des champs saisis dans le panneau de création de vente
        String libelle = vue.getLibelleVenteSaisi();
        String dateVente = vue.getDateVenteSaisie(); // Format attendu : AAAA-MM-JJ
        String description = vue.getDescriptionVenteSaisie();

        // 2. Vérification basique avant d'appeler le modèle
        if (libelle.isEmpty() || dateVente.isEmpty()) {
            vue.afficherMessageVente("Veuillez renseigner au moins le libellé et la date (AAAA-MM-JJ).");
            return;
        }

        // 3. Appel à Modele pour insérer la vente en base MySQL
        boolean ajoutOk = Modele.ajouterVente(libelle, dateVente, description, idCreateur);

        // 4. Mise à jour de l'interface selon le résultat (sans boîte de dialogue)
        if (ajoutOk) {
            vue.afficherMessageVente("Vente ajoutée avec succès : " + libelle);
            vue.viderChampsVente();

            // Recharge la liste des ventes (ex. dans la JComboBox) pour inclure la nouvelle vente
            ArrayList<Vente> ventes = Modele.getLesVentes();
            vue.actualiserListeVentes(ventes);
        } else {
            vue.afficherMessageVente("Erreur lors de l'ajout de la vente.");
        }
    }
}
