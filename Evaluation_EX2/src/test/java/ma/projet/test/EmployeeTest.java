package ma.projet.test;

import ma.projet.classes.Employee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTest {

    @Test
    public void employeeGettersSetters() {
        Employee e = new Employee();
        e.setNom("Dupont");
        e.setPrenom("Jean");

        assertEquals("Dupont", e.getNom());
        assertEquals("Jean", e.getPrenom());
    }

    @Test
    public void projectChefAssociation() {
        ma.projet.classes.Project p = new ma.projet.classes.Project();
        Employee chef = new Employee();
        chef.setNom("Martin");
        chef.setPrenom("Alice");

        p.setChef(chef);

        assertNotNull(p.getChef());
        assertEquals("Alice", p.getChef().getPrenom());
    }

    @Test
    public void defaultValues() {
        Employee e = new Employee();
        // By default, uninitialized id (primitive int) is 0
        assertEquals(0, e.getId());
        // Telephone not initialized should be null
        assertNull(e.getTelephone());
    }
}
