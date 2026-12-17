package vue;

import  Controleur.ControleurArticle;
import  Controleur.ControleurConnexion;
import  Controleur.ControleurStatistiques;
import Controleur.ControleurVente;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import classeMetier.Article;
import classeMetier.Vente;

/**
 * Fenêtre principale unique (JFrame) de l'application Fripouilles.
 * Elle est découpée en plusieurs JPanel et utilise un CardLayout pour afficher
 * l'écran actif (connexion, ventes, catalogue d'articles, statistiques)
 * sans multiplier les boîtes de dialogue.
 */
public class FenetrePrincipale extends JFrame {

    // Noms des écrans pour le CardLayout
    public static final String ECRAN_CONNEXION = "CONNEXION";
    public static final String ECRAN_VENTE = "VENTE";
    public static final String ECRAN_ARTICLE = "ARTICLE";
    public static final String ECRAN_STATISTIQUES = "STATISTIQUES";

    // Conteneurs principaux et gestionnaire d'écrans
    private JPanel panelGlobal;
    private JPanel panelHaut;
    private JPanel panelCartes;
    private CardLayout cardLayout;

    // Barre de navigation en haut (permet de basculer entre les panneaux)
    private JLabel lblUtilisateurConnecte;
    private JButton btnAllerConnexion;
    private JButton btnAllerVentes;
    private JButton btnAllerArticles;
    private JButton btnAllerStats;

    // --- Composants du panneau CONNEXION ---
    private JPanel panelConnexion;
    private JTextField jtfLogin;
    private JPasswordField jpfMdp;
    private JButton btnConnexion;
    private JLabel lblMessageConnexion;

    // --- Composants du panneau VENTE ---
    private JPanel panelVente;
    private JTextField jtfLibelleVente;
    private JTextField jtfDateVente;
    private JTextField jtfDescriptionVente;
    private JButton btnAjouterVente;
    private JComboBox<String> comboVentes; // À adapter avec IndexLibelle pour garder l'id_vente
    private JLabel lblMessageVente;

    // --- Composants du panneau ARTICLE (catalogue d'une vente) ---
    private JPanel panelArticle;
    private JTextField jtfLibelleArticle;
    private JTextField jtfCategorieArticle;
    private JTextField jtfTailleArticle;
    private JTextField jtfEtatArticle;
    private JTextField jtfPrixArticle;
    private JButton btnAjouterArticle;
    private JButton btnSupprimerArticle;
    private JTable tableArticles;
    private DefaultTableModel modeleTableArticles;
    private JLabel lblMessageArticle;

    // --- Composants du panneau STATISTIQUES ---
    private JPanel panelStatistiques;
    private JButton btnAfficherStats;
    private JLabel lblTitreVenteStats;
    private JLabel lblNbArticlesStats;
    private JLabel lblMontantTotalStats;
    private JLabel lblMessageStats;

    // Références vers les contrôleurs
    private ControleurConnexion controleurConnexion;
    private ControleurVente controleurVente;
    private ControleurArticle controleurArticle;
    private ControleurStatistiques controleurStatistiques;

    /**
     * Constructeur de la fenêtre principale.
     */
    public FenetrePrincipale() {
        this.setTitle("Fripouilles - Gestion des ventes et catalogues");
        this.setSize(820, 560);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Barre de menu optionnelle (conforme au cours sur JMenuBar)
        initialiserMenuBar();

        // Conteneur global en BorderLayout
        panelGlobal = new JPanel(new BorderLayout(10, 10));

        // Panneau supérieur : barre d'information et navigation entre panneaux
        initialiserPanelHaut();
        panelGlobal.add(panelHaut, BorderLayout.NORTH);

        // Panneau central : CardLayout contenant les différents JPanel métiers
        cardLayout = new CardLayout();
        panelCartes = new JPanel(cardLayout);

        initialiserPanelConnexion();
        initialiserPanelVente();
        initialiserPanelArticle();
        initialiserPanelStatistiques();

        panelCartes.add(panelConnexion, ECRAN_CONNEXION);
        panelCartes.add(panelVente, ECRAN_VENTE);
        panelCartes.add(panelArticle, ECRAN_ARTICLE);
        panelCartes.add(panelStatistiques, ECRAN_STATISTIQUES);

        panelGlobal.add(panelCartes, BorderLayout.CENTER);

        // Branchement des contrôleurs
        controleurConnexion = new ControleurConnexion(this);
        btnConnexion.addActionListener(controleurConnexion);

        // Navigation simple entre les JPanel
        btnAllerConnexion.addActionListener(e -> afficherEcran(ECRAN_CONNEXION));
        btnAllerVentes.addActionListener(e -> afficherEcran(ECRAN_VENTE));
        btnAllerArticles.addActionListener(e -> afficherEcran(ECRAN_ARTICLE));
        btnAllerStats.addActionListener(e -> afficherEcran(ECRAN_STATISTIQUES));

        this.getContentPane().add(panelGlobal);
        afficherEcran(ECRAN_CONNEXION);
        this.setVisible(true);
    }

    /**
     * Initialise la barre de menu de la fenêtre.
     */
    private void initialiserMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuNavigation = new JMenu("Navigation");

        JMenuItem itemConnexion = new JMenuItem("Connexion");
        JMenuItem itemVentes = new JMenuItem("Ventes");
        JMenuItem itemArticles = new JMenuItem("Catalogue articles");
        JMenuItem itemStats = new JMenuItem("Statistiques");

        itemConnexion.addActionListener(e -> afficherEcran(ECRAN_CONNEXION));
        itemVentes.addActionListener(e -> afficherEcran(ECRAN_VENTE));
        itemArticles.addActionListener(e -> afficherEcran(ECRAN_ARTICLE));
        itemStats.addActionListener(e -> afficherEcran(ECRAN_STATISTIQUES));

        menuNavigation.add(itemConnexion);
        menuNavigation.add(itemVentes);
        menuNavigation.add(itemArticles);
        menuNavigation.add(itemStats);

        menuBar.add(menuNavigation);
        this.setJMenuBar(menuBar);
    }

    /**
     * Initialise le JPanel du haut (utilisateur connecté + boutons de navigation).
     */
    private void initialiserPanelHaut() {
        panelHaut = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        lblUtilisateurConnecte = new JLabel("Non connecté");
        btnAllerConnexion = new JButton("Connexion");
        btnAllerVentes = new JButton("Ventes");
        btnAllerArticles = new JButton("Articles");
        btnAllerStats = new JButton("Statistiques");

        panelHaut.add(lblUtilisateurConnecte);
        panelHaut.add(btnAllerConnexion);
        panelHaut.add(btnAllerVentes);
        panelHaut.add(btnAllerArticles);
        panelHaut.add(btnAllerStats);
    }

    /**
     * Initialise le JPanel de connexion.
     */
    private void initialiserPanelConnexion() {
        panelConnexion = new JPanel(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        jtfLogin = new JTextField();
        jpfMdp = new JPasswordField();
        form.add(new JLabel("Identifiant :"));
        form.add(jtfLogin);
        form.add(new JLabel("Mot de passe :"));
        form.add(jpfMdp);

        JPanel bas = new JPanel(new FlowLayout());
        btnConnexion = new JButton("Se connecter");
        lblMessageConnexion = new JLabel("");
        bas.add(btnConnexion);
        bas.add(lblMessageConnexion);

        panelConnexion.add(form, BorderLayout.CENTER);
        panelConnexion.add(bas, BorderLayout.SOUTH);
    }

    /**
     * Initialise le JPanel de gestion des ventes.
     */
    private void initialiserPanelVente() {
        panelVente = new JPanel(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        jtfLibelleVente = new JTextField();
        jtfDateVente = new JTextField();
        jtfDescriptionVente = new JTextField();

        form.add(new JLabel("Libellé de la vente :"));
        form.add(jtfLibelleVente);
        form.add(new JLabel("Date (AAAA-MM-JJ) :"));
        form.add(jtfDateVente);
        form.add(new JLabel("Description :"));
        form.add(jtfDescriptionVente);

        JPanel bas = new JPanel(new FlowLayout());
        btnAjouterVente = new JButton("Créer la vente");
        comboVentes = new JComboBox<>();
        lblMessageVente = new JLabel("");

        bas.add(new JLabel("Vente active :"));
        bas.add(comboVentes);
        bas.add(btnAjouterVente);
        bas.add(lblMessageVente);

        panelVente.add(form, BorderLayout.CENTER);
        panelVente.add(bas, BorderLayout.SOUTH);
    }

    /**
     * Initialise le JPanel de gestion du catalogue d'articles d'une vente.
     */
    private void initialiserPanelArticle() {
        panelArticle = new JPanel(new BorderLayout(10, 10));

        // Formulaire d'ajout d'article
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        jtfLibelleArticle = new JTextField();
        jtfCategorieArticle = new JTextField();
        jtfTailleArticle = new JTextField();
        jtfEtatArticle = new JTextField();
        jtfPrixArticle = new JTextField();

        form.add(new JLabel("Libellé :"));
        form.add(jtfLibelleArticle);
        form.add(new JLabel("Catégorie :"));
        form.add(jtfCategorieArticle);
        form.add(new JLabel("Taille :"));
        form.add(jtfTailleArticle);
        form.add(new JLabel("État :"));
        form.add(jtfEtatArticle);
        form.add(new JLabel("Prix (€) :"));
        form.add(jtfPrixArticle);

        // Tableau des articles dans un JScrollPane (conforme à la fiche JTable)
        String[] colonnes = {"ID", "Libellé", "Catégorie", "Taille", "État", "Prix"};
        modeleTableArticles = new DefaultTableModel(colonnes, 0);
        tableArticles = new JTable(modeleTableArticles);
        JScrollPane scrollPane = new JScrollPane(tableArticles);

        // Boutons et zone de message
        JPanel bas = new JPanel(new FlowLayout());
        btnAjouterArticle = new JButton("Ajouter l'article");
        btnSupprimerArticle = new JButton("Supprimer l'article sélectionné");
        lblMessageArticle = new JLabel("");

        bas.add(btnAjouterArticle);
        bas.add(btnSupprimerArticle);
        bas.add(lblMessageArticle);

        JPanel hautArticle = new JPanel(new BorderLayout());
        hautArticle.add(form, BorderLayout.CENTER);
        hautArticle.add(bas, BorderLayout.SOUTH);

        panelArticle.add(hautArticle, BorderLayout.NORTH);
        panelArticle.add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Initialise le JPanel des statistiques d'une vente.
     */
    private void initialiserPanelStatistiques() {
        panelStatistiques = new JPanel(new GridLayout(5, 1, 10, 10));

        btnAfficherStats = new JButton("Actualiser les statistiques de la vente");
        lblTitreVenteStats = new JLabel("Vente : -");
        lblNbArticlesStats = new JLabel("Nombre d'articles : 0");
        lblMontantTotalStats = new JLabel("Montant total : 0.00 €");
        lblMessageStats = new JLabel("");

        controleurStatistiques = new ControleurStatistiques(this);
        btnAfficherStats.addActionListener(controleurStatistiques);

        panelStatistiques.add(btnAfficherStats);
        panelStatistiques.add(lblTitreVenteStats);
        panelStatistiques.add(lblNbArticlesStats);
        panelStatistiques.add(lblMontantTotalStats);
        panelStatistiques.add(lblMessageStats);
    }

    /**
     * Enregistre l'utilisateur connecté et initialise les contrôleurs nécessitant son ID.
     */
    public void definirUtilisateurConnecte(int idUtilisateur, String nomComplet, String role) {
        lblUtilisateurConnecte.setText("Connecté : " + nomComplet + " (" + role + ")");

        controleurVente = new ControleurVente(this, idUtilisateur);
        btnAjouterVente.addActionListener(controleurVente);

        controleurArticle = new ControleurArticle(this, idUtilisateur);
        btnAjouterArticle.addActionListener(controleurArticle);
        btnSupprimerArticle.addActionListener(controleurArticle);
    }

    /**
     * Bascule vers l'un des panneaux de la fenêtre.
     */
    public void afficherEcran(String nomEcran) {
        cardLayout.show(panelCartes, nomEcran);
    }

    // --- Méthodes appelées par ControleurConnexion ---
    public String getLoginSaisi() {
        return jtfLogin.getText().trim();
    }

    public String getMotDePasseSaisi() {
        return new String(jpfMdp.getPassword());
    }

    public void afficherMessageConnexion(String message) {
        lblMessageConnexion.setText(message);
    }

    // --- Méthodes appelées par ControleurVente ---
    public String getLibelleVenteSaisi() {
        return jtfLibelleVente.getText().trim();
    }

    public String getDateVenteSaisie() {
        return jtfDateVente.getText().trim();
    }

    public String getDescriptionVenteSaisie() {
        return jtfDescriptionVente.getText().trim();
    }

    public void afficherMessageVente(String message) {
        lblMessageVente.setText(message);
    }

    public void viderChampsVente() {
        jtfLibelleVente.setText("");
        jtfDateVente.setText("");
        jtfDescriptionVente.setText("");
    }

    public void actualiserListeVentes(ArrayList<Vente> ventes) {
        comboVentes.removeAllItems();
        for (Vente v : ventes) {
            // Astuce : tu peux remplacer par IndexLibelle(String.valueOf(v.getIdVente()), v.getLibelle())
            comboVentes.addItem(v.getIdVente() + " - " + v.getLibelle());
        }
    }

    // --- Méthodes appelées par ControleurArticle et ControleurStatistiques ---
    public int getIdVenteSelectionnee() {
        Object item = comboVentes.getSelectedItem();
        if (item == null) {
            return -1;
        }
        String texte = item.toString();
        try {
            // Si tu utilises IndexLibelle, remplace par :
            // return Integer.parseInt(((IndexLibelle) item).getIndex());
            return Integer.parseInt(texte.split(" - ")[0].trim());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    public JButton getBtnAjouterArticle() {
        return btnAjouterArticle;
    }

    public JButton getBtnSupprimerArticle() {
        return btnSupprimerArticle;
    }

    public String getLibelleArticleSaisi() {
        return jtfLibelleArticle.getText().trim();
    }

    public String getCategorieArticleSaisie() {
        return jtfCategorieArticle.getText().trim();
    }

    public String getTailleArticleSaisie() {
        return jtfTailleArticle.getText().trim();
    }

    public String getEtatArticleSaisi() {
        return jtfEtatArticle.getText().trim();
    }

    public String getPrixArticleSaisi() {
        return jtfPrixArticle.getText().trim();
    }

    public int getIdArticleSelectionne() {
        int ligne = tableArticles.getSelectedRow();
        if (ligne == -1) {
            return -1;
        }
        return Integer.parseInt(modeleTableArticles.getValueAt(ligne, 0).toString());
    }

    public void afficherMessageArticle(String message) {
        lblMessageArticle.setText(message);
    }

    public void viderChampsArticle() {
        jtfLibelleArticle.setText("");
        jtfCategorieArticle.setText("");
        jtfTailleArticle.setText("");
        jtfEtatArticle.setText("");
        jtfPrixArticle.setText("");
    }

    public void afficherArticlesVente(ArrayList<Article> articles) {
        modeleTableArticles.setRowCount(0);
        for (Article a : articles) {
            modeleTableArticles.addRow(new Object[]{
                a.getIdArticle(),
                a.getLibelle(),
                a.getCategorie(),
                a.getTaille(),
                a.getEtat(),
                a.getPrix()
            });
        }
    }

    // --- Méthodes appelées par ControleurStatistiques ---
    public void afficherStatistiquesVente(String libelleVente, int nbArticles, double montantTotal) {
        lblTitreVenteStats.setText("Vente : " + libelleVente);
        lblNbArticlesStats.setText("Nombre d'articles : " + nbArticles);
        lblMontantTotalStats.setText(String.format("Montant total : %.2f €", montantTotal));
    }

    public void afficherMessageStatistiques(String message) {
        lblMessageStats.setText(message);
    }
}
