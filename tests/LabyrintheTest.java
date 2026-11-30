

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LabyrintheTest {

    @Test
    void test_type_cases() {
        Labyrinthe laby = new Labyrinthe("LabExemple1.txt");

        Case c00 = laby.get_case(0,0);
        assertTrue(c00 instanceof Mur, "Case (0,0) devrait être un Mur");

        Case c11 = laby.get_case(1,1);
        assertTrue(c11 instanceof CaseTraversable, "Case (1,1) devrait être une CaseTraversable");

        Case c02 = laby.get_case(0,2);
        assertTrue(c02 instanceof Mur, "Case (0,2) devrait être un Mur");

        assertFalse(c00.est_libre());
        assertTrue(c11.est_libre());
        assertTrue((c02.get_x() == 0 && c02.get_y() == 2));

    }

    @Test 
    void test_dimension() {
        Labyrinthe laby = new Labyrinthe("LabExemple1.txt");

        assertEquals(laby.get_hauteur(),4);
        assertEquals(laby.get_largeur(), 5);
    }

    @Test
    void test_bille(){
        
    }
}
