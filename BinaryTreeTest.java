import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BinaryTreeTest {

    private BinaryTree<Association<String, String>> bst;

    @BeforeEach
    public void setUp() {
        bst = new BinaryTree<>();

        bst.insert(new Association<>("chien", "perro"));
        bst.insert(new Association<>("chat", "gato"));
        bst.insert(new Association<>("maison", "casa"));
    }

    // =========================
    // TEST INSERT
    // =========================
    @Test
    public void testInsertAndSearch() {
        Association<String, String> result = bst.search(new Association<>("chat", null));

        assertNotNull(result);
        assertEquals("gato", result.getValue());
    }

    // =========================
    // TEST SEARCH EXISTENTE
    // =========================
    @Test
    public void testSearchExisting() {
        Association<String, String> result = bst.search(new Association<>("chien", null));

        assertNotNull(result);
        assertEquals("perro", result.getValue());
    }

    // =========================
    // TEST SEARCH NO EXISTENTE
    // =========================
    @Test
    public void testSearchNonExisting() {
        Association<String, String> result = bst.search(new Association<>("voiture", null));

        assertNull(result);
    }

    // =========================
    // TEST ORDEN (IN-ORDER)
    // =========================
    @Test
    public void testInOrderNotEmpty() {
        // No valida contenido exacto, pero asegura que no falle
        assertDoesNotThrow(() -> bst.inOrder());
    }
}
