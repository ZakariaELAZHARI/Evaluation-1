package ma.projet.test;

import ma.projet.classes.Employe;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeTest {

    @Test
    public void employeGettersSetters() {
        Employe e = new Employe();
        e.setNom("Dupont");
        e.setPrenom("Jean");

        assertEquals("Dupont", e.getNom());
        assertEquals("Jean", e.getPrenom());
    }

    @Test
    public void projetChefAssociation() {
        ma.projet.classes.Projet p = new ma.projet.classes.Projet();
        Employe chef = new Employe();
        chef.setNom("Martin");
        chef.setPrenom("Alice");

        p.setChef(chef);

        assertNotNull(p.getChef());
        assertEquals("Alice", p.getChef().getPrenom());
    }

    @Test
    public void defaultValues() {
        Employe e = new Employe();
        // Par défaut, l'id non initialisé (type primitif int) vaut 0
        assertEquals(0, e.getId());
        // Téléphone non initialisé doit être null
        assertNull(e.getTelephone());
    }
}
