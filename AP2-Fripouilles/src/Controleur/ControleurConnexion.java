package Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modele.Modele;
import classeMetier.Utilisateur;
import vue.FenetrePrincipale;

/**
 * Contrôleur chargé de gérer l'action de connexion de l'utilisateur.
 * Il fait le lien entre la vue (FenetrePrincipale) et le modèle (Modele).
 */
public class ControleurConnexion implements ActionListener {

    // Référence vers la fenêtre Swing pour lire les saisies et mettre à jour l'affichage
    private FenetrePrincipale vue;

    /**
     * Constructeur recevant la fenêtre à piloter.
     * @param vue la fenêtre principale de l'application
     */
    public ControleurConnexion(FenetrePrincipale vue) {
        this.vue = vue;
    }

    /**
     * Méthode déclenchée automatiquement lors du clic sur le bouton de connexion.
     * @param e événement déclenché par le composant Swing
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. Récupération des champs saisis dans la vue
        String login = vue.getLoginSaisi();
        String motDePasse = vue.getMotDePasseSaisi();

        // 2. Contrôle simple des champs vides avant d'interroger la base
        if (login.isEmpty() || motDePasse.isEmpty()) {
            vue.afficherMessageConnexion("Veuillez saisir un identifiant et un mot de passe.");
            return;
        }

        // 3. Appel au modèle pour vérifier l'authentification en base MySQL
        Utilisateur utilisateur = Modele.connexionUtilisateur(login, motDePasse);

        // 4. Traitement du résultat et mise à jour de l'interface (sans boîte de dialogue)
        if (utilisateur != null) {
            // Authentification réussie : on affiche l'identité et le rôle dans la fenêtre
            vue.afficherMessageConnexion(
                "Bienvenue " + utilisateur.getPrenom() + " " + utilisateur.getNom()
                + " (Rôle : " + utilisateur.getRole() + ")"
            );

            // activer / afficher le panneau correspondant au rôle
            // (SECRETAIRE, MAIRE ou BENEVOLE) dans la fenêtre principale
        } else {
            // Identifiants incorrects ou compte inactif
            vue.afficherMessageConnexion("Identifiants incorrects ou compte inactif.");
        }
    }
}