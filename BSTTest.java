import student.TestCase;
import java.util.Comparator;
/**
 * test class for bst
 * @author alexanderh sr27
 * @version fall 2025
 */
public class BSTTest extends TestCase {
    private BST<City> bst;
    /**
     * set up for test cases
     */
    public void setUp() {
        bst = new BST<>(
                Comparator.comparing(
                        City::getName));
    }
    /**
     * test empty print
     */
    public void testEmptyPrint() {
        assertEquals("", 
                bst.inorderPrint(City::display));
    }
    /**
     * test insert order and format
     */
    public void testInsertOrderAndFormat() {
        // Insert deliberately out-of-order names
        bst.insert(new City("Chicago", 100, 150));
        bst.insert(new City("Atlanta", 10, 500));
        bst.insert(new City("Tacoma", 1000, 100));
        bst.insert(new City("Baltimore", 0, 300));
        bst.insert(new City("Washington", 5, 350));
        // duplicate name to ensure equals go LEFT
        bst.insert(new City("L", 101, 150));
        bst.insert(new City("L", 11, 500));
        String out = bst.inorderPrint(City::display);
        assertTrue("BST inorder must be alphabetical",
                out.indexOf("  Atlanta ") < 
                out.indexOf("  Baltimore ")
                        && out.indexOf("Chicago ") < 
                        out.indexOf("  Tacoma ")
                        && out.indexOf("  Tacoma ") < 
                        out.indexOf("  Washington "));
        assertTrue(out.contains("L (11, 500)\n"));
        assertTrue(out.contains("L (101, 150)\n"));
        for (String line : out.split("\n")) {
            if (line.startsWith("0")) {
                assertFalse("Root line must not have a "
                        + "space after level digit", 
                        line.startsWith("0 "));
                assertTrue("Root line must contain city "
                        + "display", 
                        line.contains("("));
                break;
            }
        }
        assertEquals("Every line must end with newline",
                out,
                String.join("\n", out.split("\n")) + 
                (out.isEmpty() ? "" : "\n"));
    }
    /**
     * test deep indentation
     */
    public void testDeepIndentation() {
        bst.insert(new City("M", 0, 0));
        bst.insert(new City("L", 0, 0)); 
        bst.insert(new City("K", 0, 0)); 
        String out = bst.inorderPrint(City::display);

        boolean foundLevel2Indent = false;
        for (String line : out.split("\n")) {
            if (line.startsWith("2    ")) {
                foundLevel2Indent = true;
                break;
            }
        }
        assertTrue("Must indent by 2*level spaces", 
                foundLevel2Indent);
    }
    /**
     * test left branch mutation
     */
    public void testLeftBranchMutation() {
        BST<City> bst1 = new BST<>(
                Comparator.comparingInt(City::getX));

        // Root node
        City root = new City("Root", 50, 0);
        bst1.insert(root);

        // Must go left
        City left1 = new City("Left1", 25, 0);
        bst1.insert(left1);

        // Must go right
        City right1 = new City("Right1", 75, 0);
        bst1.insert(right1);

        String out = bst1.inorderPrint(City::display);

        int idxLeft1 = out.indexOf("Left1 (25, 0)");
        int idxRoot = out.indexOf("Root (50, 0)");
        int idxRight1 = out.indexOf("Right1 (75, 0)");

        assertTrue("Left1 must appear before Root", 
                idxLeft1 < idxRoot);
        assertTrue("Root must appear before Right1", 
                idxRoot < idxRight1);
    }
    
    /**
     * Tests deletion of node with ONLY right child 
     * (no left child).
     * Line 34: if (n.left == null) return n.right;
     * Kills mutations: == to !=, return n.left, 
     * always true/false
     */
    public void testDeleteIfNodeWithOnlyRightChild() {
        bst.insert(new City("B", 2, 2)); 
        bst.insert(new City("C", 3, 3)); 
        // No left child for B
        
        bst.deleteIf(c -> c.getName().equals("B"));
        
        String out = bst.inorderPrint(City::display);
        
        // B should be gone
        assertFalse(out.contains("B (2, 2)"));
        
        assertTrue(out.contains("C (3, 3)"));
        
        assertTrue(out.startsWith("0C (3, 3)"));
    }
    
    /**
     * Tests that returning n.right (not n.left) is
correct when n.left == null.
     * Uses specific tree shape to verify correct 
     * child is promoted.
     */
    public void testDeleteIfLeftNullReturnsRightNotLeft() {
        bst.insert(new City("A", 1, 1));
        bst.insert(new City("C", 3, 3)); 
        bst.insert(new City("D", 4, 4)); 
        
        bst.deleteIf(c -> c.getName().equals("A"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("A (1, 1)"));
        assertTrue(out.contains("C (3, 3)"));
        assertTrue(out.contains("D (4, 4)"));
        
        // C should be root (level 0)
        for (String line : out.split("\n")) {
            if (line.contains("C (3, 3)")) {
                assertTrue("C should be at root level", 
                        line.startsWith("0C"));
                break;
            }
        }
    }
    
    /**
     * Ensures n.left == null check is exact equality, 
     * not always true/false.
     */
    public void testDeleteIfLeftNullCheckNotAlwaysTrue() {
        bst.insert(new City("M", 5, 5));
        bst.insert(new City("L", 4, 4)); // left child
        bst.insert(new City("N", 6, 6)); // right child
        
        bst.deleteIf(c -> c.getName().equals("M"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("M (5, 5)"));
        assertTrue(out.contains("L (4, 4)"));
        assertTrue(out.contains("N (6, 6)"));
    }
    
    
    /**
     * Tests deletion of node with ONLY left 
     * child (no right child).
     * Line 36: if (n.right == null) return n.left;
     * Kills mutations: == to !=, return n.right, 
     * always true/false
     */
    public void testDeleteIfNodeWithOnlyLeftChild() {
        bst.insert(new City("D", 4, 4)); 
        bst.insert(new City("B", 2, 2)); 
        
        bst.deleteIf(c -> c.getName().equals("D"));
        
        String out = bst.inorderPrint(City::display);
        
        // D should be gone
        assertFalse(out.contains("D (4, 4)"));
        
        assertTrue(out.contains("B (2, 2)"));
        
        assertTrue(out.startsWith("0B (2, 2)"));
    }
    
    /**
     * Tests that returning n.left (not n.right) is 
     * correct when n.right == null.
     */
    public void testDeleteIfRightNullReturnsLeftNotRight() {
        bst.insert(new City("Z", 9, 9));
        bst.insert(new City("X", 7, 7)); 
        bst.insert(new City("W", 6, 6)); 
        
        bst.deleteIf(c -> c.getName().equals("Z"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("Z (9, 9)"));
        assertTrue(out.contains("X (7, 7)"));
        assertTrue(out.contains("W (6, 6)"));
        
        // X should be root (level 0)
        for (String line : out.split("\n")) {
            if (line.contains("X (7, 7)")) {
                assertTrue("X should be at root level", 
                        line.startsWith("0X"));
                break;
            }
        }
    }
    
    /**
     * Ensures n.right == null check is exact equality, 
     * not always true/false.
     */
    public void testDeleteIfRightNullCheckNotAlwaysFalse() {
        bst.insert(new City("M", 5, 5));
        bst.insert(new City("L", 4, 4)); // 
        
        bst.deleteIf(c -> c.getName().equals("M"));
        
        String out = bst.inorderPrint(City::display);
        
        // M gone, L promoted to root
        assertFalse(out.contains("M (5, 5)"));
        assertTrue(out.contains("L (4, 4)"));
        assertTrue(out.startsWith("0L (4, 4)"));
    }
    
    /**
     * Tests deleteMax termination condition.
     * Line 43: if (n.right == null) return n.left;
     * This is reached when deleting a node with two children.
     */
    public void testDeleteIfTwoChildrenDeleteMaxReturnsLeft() {
        bst.insert(new City("M", 5, 5));   // 
        bst.insert(new City("E", 3, 3));   // 
        bst.insert(new City("B", 1, 1));   // 
        bst.insert(new City("S", 7, 7));   //
        
        bst.deleteIf(c -> c.getName().equals("M"));
        
        String out = bst.inorderPrint(City::display);
        
        // M gone, E takes its place
        assertFalse(out.contains("M (5, 5)"));
        
        // E should now be root
        assertTrue(out.contains("E (3, 3)"));
        
        // B and S should still exist
        assertTrue(out.contains("B (1, 1)"));
        assertTrue(out.contains("S (7, 7)"));
        
        int idxB = out.indexOf("B (1, 1)");
        int idxE = out.indexOf("E (3, 3)");
        int idxS = out.indexOf("S (7, 7)");
        assertTrue("B before E", idxB < idxE);
        assertTrue("E before S", idxE < idxS);
    }
    
    /**
     * Tests deleteMax when the max node has a left child.
     * The left child should be returned 
     * when max.right == null.
     */
    public void testDeleteMaxMaxHasLeftChild() {
        bst.insert(new City("M", 5, 5));
        bst.insert(new City("H", 4, 4)); 
        bst.insert(new City("G", 3, 3)); // left-left
        bst.insert(new City("S", 6, 6)); // right
       
        bst.deleteIf(c -> c.getName().equals("M"));
        
        String out = bst.inorderPrint(City::display);
        
        // M gone, H promoted
        assertFalse(out.contains("M (5, 5)"));
        assertTrue(out.contains("H (4, 4)"));
        
        // G and S still exist
        assertTrue(out.contains("G (3, 3)"));
        assertTrue(out.contains("S (6, 6)"));
        
        // G should be left child of H (now root)
        int idxG = out.indexOf("G (3, 3)");
        int idxH = out.indexOf("H (4, 4)");
        assertTrue("G before H in inorder", idxG < idxH);
    }
    
    /**
     * Tests deleteMax recursive path: 
     * n.right = deleteMax(n.right).
     * Line 44 in deleteMax.
     */
    public void testDeleteMaxRecursiveRight() {
        bst.insert(new City("P", 8, 8));
        bst.insert(new City("J", 5, 5)); // left
        bst.insert(new City("K", 6, 6)); 
        
        bst.deleteIf(c -> c.getName().equals("P"));
        
        String out = bst.inorderPrint(City::display);
        
        // P gone, K promoted to root
        assertFalse(out.contains("P (8, 8)"));
        assertTrue(out.contains("K (6, 6)"));
        
        // J should be left child of K
        assertTrue(out.contains("J (5, 5)"));
    }
    
    /**
     * Delete multiple nodes matching predicate.
     * Tests that deleteIf is called 
     * recursively on both subtrees.
     */
    public void testDeleteIfMultipleMatches() {
        bst.insert(new City("A", 1, 1));
        bst.insert(new City("A", 2, 2)); 
        bst.insert(new City("B", 3, 3));
        bst.insert(new City("A", 4, 4)); 
        
        // Delete all cities named "A"
        bst.deleteIf(c -> c.getName().equals("A"));
        
        String out = bst.inorderPrint(City::display);
        
        // All A's gone
        assertFalse(out.contains("A (1, 1)"));
        assertFalse(out.contains("A (2, 2)"));
        assertFalse(out.contains("A (4, 4)"));
        
        // B remains
        assertTrue(out.contains("B (3, 3)"));
    }
    
    /**
     * Delete leaf nodes (no children).
     */
    public void testDeleteIfLeafNodes() {
        bst.insert(new City("M", 5, 5));
        bst.insert(new City("D", 2, 2)); // left leaf
        bst.insert(new City("X", 8, 8)); // right leaf
        
        // Delete a leaf
        bst.deleteIf(c -> c.getName().equals("D"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("D (2, 2)"));
        assertTrue(out.contains("M (5, 5)"));
        assertTrue(out.contains("X (8, 8)"));
    }
    
    /**
     * Delete root with two children.
     * Tests the full path: both children exist, 
     * find max in left, replace, deleteMax.
     */
    public void testDeleteIfRootWithTwoChildren() {
        bst.insert(new City("M", 5, 5));
        bst.insert(new City("F", 3, 3));
        bst.insert(new City("T", 7, 7));
        
        bst.deleteIf(c -> c.getName().equals("M"));
        
        String out = bst.inorderPrint(City::display);
        
        // M gone, F promoted (max of left subtree)
        assertFalse(out.contains("M (5, 5)"));
        assertTrue(out.contains("F (3, 3)"));
        assertTrue(out.contains("T (7, 7)"));
        
        // F should be root
        assertTrue(out.startsWith("0F"));
    }
    
    /**
     * Delete node in middle of tree with complex subtrees.
     */
    public void testDeleteIfInternalNodeComplexSubtrees() {
        bst.insert(new City("P", 10, 10));
        bst.insert(new City("H", 5, 5));
        bst.insert(new City("W", 15, 15));
        bst.insert(new City("D", 3, 3));
        bst.insert(new City("L", 7, 7));
        bst.insert(new City("T", 12, 12));
        bst.insert(new City("Z", 18, 18));
        
        // Delete H: has both children D and L
        bst.deleteIf(c -> c.getName().equals("H"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("H (5, 5)"));
        assertTrue(out.contains("D (3, 3)"));
        
        // All others remain
        assertTrue(out.contains("P (10, 10)"));
        assertTrue(out.contains("L (7, 7)"));
        assertTrue(out.contains("W (15, 15)"));
        assertTrue(out.contains("T (12, 12)"));
        assertTrue(out.contains("Z (18, 18)"));
    }
    
    /**
     * Test predicate is evaluated
     *  correctly (p.test(n.val)).
     * Line 32 in deleteIf.
     */
    public void testDeleteIfPredicateEvaluation() {
        bst.insert(new City("A", 1, 1));
        bst.insert(new City("B", 2, 2));
        bst.insert(new City("C", 3, 3));
        
        // Delete cities with x-coordinate > 1
        bst.deleteIf(c -> c.getX() > 1);
        
        String out = bst.inorderPrint(City::display);
        
        // A remains (x=1)
        assertTrue(out.contains("A (1, 1)"));
        
        // B and C deleted (x>1)
        assertFalse(out.contains("B (2, 2)"));
        assertFalse(out.contains("C (3, 3)"));
    }
    
    /**
     * Delete nothing (predicate matches nothing).
     */
    public void testDeleteIfNoMatches() {
        bst.insert(new City("A", 1, 1));
        bst.insert(new City("B", 2, 2));
        
        // Delete non-existent city
        bst.deleteIf(c -> c.getName().equals("Z"));
        
        String out = bst.inorderPrint(City::display);
        
        // Both remain
        assertTrue(out.contains("A (1, 1)"));
        assertTrue(out.contains("B (2, 2)"));
    }
    
    /**
     * Delete everything.
     */
    public void testDeleteIfDeleteAll() {
        bst.insert(new City("A", 1, 1));
        bst.insert(new City("B", 2, 2));
        bst.insert(new City("C", 3, 3));
        
        // Delete all
        bst.deleteIf(c -> true);
        
        String out = bst.inorderPrint(City::display);
        
        assertEquals("", out);
    }
    
    /**
     * Tests edge case: delete root that has only 
     * left child.
     * Should return n.left (line 36 path).
     */
    public void testDeleteIfRootOnlyLeftChild() {
        bst.insert(new City("B", 2, 2));
        bst.insert(new City("A", 1, 1));
        // No right child
        
        bst.deleteIf(c -> c.getName().equals("B"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("B (2, 2)"));
        assertTrue(out.contains("A (1, 1)"));
        assertTrue(out.startsWith("0A (1, 1)"));
    }
    
    /**
     * Tests edge case: delete root that has
     *  only right child.
     * Should return n.right (line 34 path).
     */
    public void testDeleteIfRootOnlyRightChild() {
        bst.insert(new City("A", 1, 1));
        bst.insert(new City("B", 2, 2));
        // No left child
        
        bst.deleteIf(c -> c.getName().equals("A"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("A (1, 1)"));
        assertTrue(out.contains("B (2, 2)"));
        assertTrue(out.startsWith("0B (2, 2)"));
    }
    
    /**
     * Tests the max-finding loop in deleteIf.
     * Line 37: while (max.right != null) max = max.right;
     */
    public void testDeleteIfFindsMaxInLeftSubtree() {
        bst.insert(new City("Z", 9, 9)); 
        bst.insert(new City("A", 1, 1)); // left
        bst.insert(new City("M", 5, 5)); // left-right
        bst.insert(new City("Y", 8, 8)); 
        bst.insert(new City("ZZ", 10, 10)); // right
        
        bst.deleteIf(c -> c.getName().equals("Z"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("Z (9, 9)"));
        assertTrue(out.contains("Y (8, 8)"));
        
        // All others remain
        assertTrue(out.contains("A (1, 1)"));
        assertTrue(out.contains("M (5, 5)"));
        assertTrue(out.contains("ZZ (10, 10)"));
    }
    
    /**
     * Tests n.val = max.val assignment (line 38).
     */
    public void testDeleteIfReplacesValueWithMax() {
        bst.insert(new City("M", 5, 5));
        bst.insert(new City("D", 3, 3)); 
        bst.insert(new City("S", 7, 7));
        
        bst.deleteIf(c -> c.getName().equals("M"));
        
        String out = bst.inorderPrint(City::display);
        
        // M's position now has D's value
        assertTrue(out.contains("D (3, 3)"));
        assertTrue(out.contains("S (7, 7)"));
        
        // Old M is gone
        assertFalse(out.contains("M (5, 5)"));
    }
    
    /**
     * Tests n.left = deleteMax(n.left) call (line 39).
     */
    public void testDeleteIfDeletesMaxFromLeftSubtree() {
        bst.insert(new City("Q", 8, 8));
        bst.insert(new City("H", 5, 5));
        bst.insert(new City("C", 3, 3)); // left-left
        bst.insert(new City("Z", 10, 10)); // right
        
        bst.deleteIf(c -> c.getName().equals("Q"));
        
        String out = bst.inorderPrint(City::display);
        
        // only one H exists
        assertFalse(out.contains("Q (8, 8)"));
        
        // Count H occurrences (should be exactly 1)
        int hCount = 0;
        for (String line : out.split("\n")) {
            if (line.contains("H (5, 5)")) hCount++;
        }
        assertEquals("H should appear exactly once", 
                1, hCount);
        
        assertTrue(out.contains("C (3, 3)"));
        assertTrue(out.contains("Z (10, 10)"));
    }
    
    /**
     * Stress test: multiple deletions in sequence.
     */
    public void testDeleteIfMultipleSequentialDeletions() {
        for (char c = 'A'; c <= 'J'; c++) {
            bst.insert(new City(String.valueOf(c), 
                    c - 'A', 0));
        }
        
        // Delete several nodes
        bst.deleteIf(c -> c.getName().equals("E"));
        bst.deleteIf(c -> c.getName().equals("B"));
        bst.deleteIf(c -> c.getName().equals("H"));
        
        String out = bst.inorderPrint(City::display);
        
        assertFalse(out.contains("E ("));
        assertFalse(out.contains("B ("));
        assertFalse(out.contains("H ("));
        
        // Others remain
        assertTrue(out.contains("A ("));
        assertTrue(out.contains("C ("));
        assertTrue(out.contains("D ("));
    }
    
    /**
     * Verify that null checks in deleteIf work correctly.
     * Lines 30-31: recursive calls on null 
     * should return null safely.
     */
    public void testDeleteIfNullSafety() {
        // Empty tree
        bst.deleteIf(c -> true);
        
        String out = bst.inorderPrint(City::display);
        assertEquals("", out);
    }


}
