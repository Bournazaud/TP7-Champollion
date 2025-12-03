package champollion;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;

	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");
	}


	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
                        "Un nouvel enseignant doit avoir 0 heures prévues");
	}

	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);

		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
                         "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");

	}

    @Test
    public void testCalculHeuresEquivalentTD() {
        untel.ajouteEnseignement(java, 10, 10, 10);

        assertEquals(33, untel.heuresPrevues(), "Le calcul de l'équivalent TD est incorrect");
    }

    @Test
    public void testSousService() {
        // Initialement 0h -> Sous service
        assertTrue(untel.enSousService(), "L'enseignant devrait être en sous-service");

        // Ajout de 200h TD -> Plus en sous service
        untel.ajouteEnseignement(uml, 0, 200, 0);
        assertFalse(untel.enSousService(), "L'enseignant ne devrait plus être en sous-service");
    }

    @Test
    public void testAjoutInterventionSucces() throws Exception {
        untel.ajouteEnseignement(uml, 0, 10, 0); // 10h TD prévues

        Intervention i = new Intervention(uml, TypeIntervention.TD, 4, "10");
        untel.ajouteIntervention(i); // On planifie 4h

        assertEquals(6, untel.resteaplanifier(uml, TypeIntervention.TD),
            "Il devrait rester 6h à planifier (10 - 4)");
    }

    @Test
    public void testAjoutInterventionDepassement() {
        untel.ajouteEnseignement(uml, 0, 10, 0); // 10h TD prévues

        Intervention i = new Intervention(uml, TypeIntervention.TD, 12, "10");

        Exception exception = assertThrows(Exception.class, () -> {
            untel.ajouteIntervention(i);
        });

        assertTrue(exception.getMessage().contains("Volume horaire dépassé"));
    }



    @Test
    public void testHeuresPrevuesPourUneAutreUE() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        assertEquals(0, untel.heuresPrevuesPourUE(java), "Ne doit pas compter les heures d'une autre UE");
    }

}
