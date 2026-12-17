package modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import classeMetier.StatistiquesVente;
import classeMetier.Utilisateur;
import classeMetier.Vente;

class ModeleTest {

	@BeforeEach
    void setUp() throws Exception {
        Modele.connectionBdd();
    }

    @AfterEach
    void tearDown() throws Exception {
        // Rien à fermer de spécial ici ou fermeture si besoin
    }

    @Test
    void testConnexionUtilisateurValide() {
        Utilisateur u = Modele.connexionUtilisateur("secretaire1", "1234");
        assertNotNull(u, "L'utilisateur valide doit être trouvé");
        assertEquals("secretaire1", u.getLogin());
        assertEquals("SECRETAIRE", u.getRole());
    }

    @Test
    void testConnexionUtilisateurInvalide() {
        Utilisateur u = Modele.connexionUtilisateur("inconnu", "mauvais_mdp");
        assertNull(u, "Un identifiant invalide doit renvoyer null");
    }
    @Test
    void testGetLesVentes() {
        ArrayList<Vente> ventes = Modele.getLesVentes();
        assertNotNull(ventes, "La liste des ventes ne doit pas être null");
    }
 
    @Test
    void testGetStatistiquesVente() {
        // 1. On ajoute une vente de test (adapte l'idCreateur à un id_utilisateur existant, ex. 1)
        boolean ajoutOk = Modele.ajouterVente(
                "Vente Test JUnit",
                "2026-12-20",
                "Vente créée pour test unitaire",
                1
        );
        assertTrue(ajoutOk, "L'ajout de la vente de test doit réussir");

        // 2. On récupère les ventes pour trouver l'id de celle qu'on vient d'ajouter
        ArrayList<Vente> ventes = Modele.getLesVentes();
        assertFalse(ventes.isEmpty(), "La liste des ventes ne doit plus être vide");

        int idVenteTest = ventes.get(ventes.size() - 1).getIdVente();

        // 3. On vérifie les statistiques de cette vente (0 article au départ -> nbArticles = 0, montantTotal = 0.0)
        StatistiquesVente stats = Modele.getStatistiquesVente(idVenteTest);
        assertNotNull(stats, "Les statistiques de la vente ne doivent pas être null");
        assertEquals(0, stats.getNombreArticles(), "Une nouvelle vente doit avoir 0 article");
        assertEquals(0.0, stats.getMontantTotal(), 0.001, "Le montant total d'une vente vide doit être 0.0");
    }
}
