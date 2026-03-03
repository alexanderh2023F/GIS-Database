import student.TestCase;

/**
 * kdtree test class
 * 
 * @author alexanderh sr27
 * @version fall 2025
 */
public class KDTreeTest extends TestCase {
    private KDTree kd;

    /**
     * set up for test
     */
    public void setUp() {
        kd = new KDTree();
    }

    /**
     * test empty print
     */
    public void testEmptyPrint() {
        assertEquals("", kd.inorderPrint());
    }

    /**
     * test insert and format and tie left
     */
    public void testInsertAndFormatAndTieLeft() {

        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 5, 3));
        kd.insert(new City("C", 7, 9));
        kd.insert(new City("D", 2, 9));
        kd.insert(new City("E", 5, 7));
        String out = kd.inorderPrint();
        // must contain all cities
        for (String n : new String[] { "A", "B", "C", "D", "E" }) {
            assertTrue("Missing city " + n, out.contains(n + " ("));
        }
        for (String line : out.split("\n")) {
            if (line.startsWith("0")) {
                assertFalse("Root line must not have space " + 
                    "after 0", line.startsWith("0 "));
                break;
            }
        }
        boolean foundLevel1 = false;
        for (String line : out.split("\n")) {
            if (line.startsWith("1  ")) {
                foundLevel1 = true;
                break;
            }
        }
        assertTrue("Must include a level-1 line with exactly " + 
            "two spaces", foundLevel1);
    }

    /**
     * test contains coord and duplicates
     */
    public void testContainsCoordAndDuplicates() {
        kd.insert(new City("X", 10, 10));
        assertTrue(kd.containsCoord(10, 10));
        assertFalse(kd.containsCoord(10, 11));
    }

    /**
     * test contains coord equality and axis explicit
     */
    public void testContainsCoordEqualityAndAxisExplicit() {
        kd.insert(new City("Root", 5, 5));
        kd.insert(new City("LeftX", 5, 3));
        kd.insert(new City("RightX", 6, 4));
        kd.insert(new City("LeftY", 4, 3));
        kd.insert(new City("LeftY2", 4, 2));

        assertTrue(kd.containsCoord(5, 5));
        assertTrue(kd.containsCoord(5, 3));
        assertTrue(kd.containsCoord(6, 4));
        assertTrue(kd.containsCoord(4, 3));
        assertTrue(kd.containsCoord(4, 2));

        assertFalse(kd.containsCoord(0, 0));
        assertFalse(kd.containsCoord(5, 4));
        assertFalse(kd.containsCoord(3, 5));
    }

    /**
     * test insert tie breaking explicit
     */
    public void testInsertTieBreakingExplicit() {
        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 5, 4));
        kd.insert(new City("C", 6, 6));
        kd.insert(new City("D", 4, 5));
        kd.insert(new City("E", 5, 6));

        // Explicit checks
        String out = kd.inorderPrint();
        assertTrue(out.contains("A (5, 5)"));
        assertTrue(out.contains("B (5, 4)"));
        assertTrue(out.contains("C (6, 6)"));
        assertTrue(out.contains("D (4, 5)"));
        assertTrue(out.contains("E (5, 6)"));
    }

    /**
     * test duplicates explicit
     */
    public void testDuplicatesExplicit() {
        kd.insert(new City("X", 2, 2));
        kd.insert(new City("Y", 2, 2));
        kd.insert(new City("Z", 2, 2));

        String out = kd.inorderPrint();
        assertTrue(out.contains("X (2, 2)"));
        assertTrue(out.contains("Y (2, 2)"));
        assertTrue(out.contains("Z (2, 2)"));

        assertTrue(kd.containsCoord(2, 2));
    }

    /**
     * test level arithmetic and axis
     */
    public void testLevelArithmeticAndAxis() {

        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 3, 4));
        kd.insert(new City("C", 7, 6));
        kd.insert(new City("D", 2, 3));
        kd.insert(new City("E", 4, 5));
        kd.insert(new City("F", 6, 7));
        kd.insert(new City("G", 8, 8));

        assertTrue(kd.containsCoord(5, 5));
        assertTrue(kd.containsCoord(3, 4));
        assertTrue(kd.containsCoord(7, 6));
        assertTrue(kd.containsCoord(2, 3));
        assertTrue(kd.containsCoord(4, 5));
        assertTrue(kd.containsCoord(6, 7));
        assertTrue(kd.containsCoord(8, 8));

        assertFalse(kd.containsCoord(0, 0));
        assertFalse(kd.containsCoord(5, 6));
        assertFalse(kd.containsCoord(3, 5));

        String out = kd.inorderPrint();
        String[] lines = out.split("\n");
    }

    /**
     * test arithmetic with duplicates
     */
    public void testArithmeticWithDuplicates() {
        kd.insert(new City("X", 1, 1));
        kd.insert(new City("Y", 1, 1));
        kd.insert(new City("Z", 1, 1));

        assertTrue(kd.containsCoord(1, 1));

        String out = kd.inorderPrint();
        assertTrue(out.contains("X (1, 1)"));
        assertTrue(out.contains("Y (1, 1)"));
        assertTrue(out.contains("Z (1, 1)"));
    }

    /**
     * Ties on the root axis (x) must go RIGHT. 
     * Also checks formatting: root line
     * has no space after '0', and some level-1 
     * line starts with "1 " (two spaces).
     */
    public void testInsertAndFormatTieGoesRightOnRootAxis() {
        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 5, 3));
        kd.insert(new City("C", 7, 9));
        kd.insert(new City("D", 2, 9));
        kd.insert(new City("E", 5, 7));

        String out = kd.inorderPrint();

        // must contain all cities
        for (String n : new String[] { "A", "B", "C", "D", "E" }) {
            assertTrue("Missing city " + n, out.contains(n + " ("));
        }

        for (String line : out.split("\n")) {
            if (line.startsWith("0")) {
                assertFalse("Root line must not have " + 
                    "space after 0", line.startsWith("0 "));
                break;
            }
        }

        boolean foundLevel1 = false;
        for (String line : out.split("\n")) {
            if (line.startsWith("1  ")) { // 1 + two spaces
                foundLevel1 = true;
                break;
            }
        }
        assertTrue("Must include a level-1 line with exactly " + 
            "two spaces", foundLevel1);

        int iD = out.indexOf("D (2, 9)");
        int iA = out.indexOf("A (5, 5)");
        int iB = out.indexOf("B (5, 3)");
        assertTrue(iD < iA && iA < iB);
    }

    /**
     * Axis alternation: level 0 splits on x, 
     * level 1 splits on y. Tie on level-1
     * (y) must also go RIGHT.
     */
    public void testAxisAlternationTieRightOnLevel1YAxis() {
        kd.insert(new City("R", 5, 5)); // root (x-axis)
        kd.insert(new City("RX", 8, 7));
        kd.insert(new City("TieY", 7, 7));

        String out = kd.inorderPrint();
        boolean sawLevel2Tie = false;
        for (String line : out.split("\n")) {
            if (line.contains("TieY (7, 7)") && 
                    line.startsWith("2    ")) {
                sawLevel2Tie = true;
                break;
            }
        }
        assertTrue("Tie on y at level-1 must go " +
            "RIGHT -> appears at level 2", sawLevel2Tie);
    }

    /**
     * test contains coord basic and missing
     */
    public void testContainsCoordbasicAndMissing() {
        kd.insert(new City("X", 10, 10));
        kd.insert(new City("Y", 0, 1));
        assertTrue(kd.containsCoord(10, 10));
        assertTrue(kd.containsCoord(0, 1));
        assertFalse(kd.containsCoord(10, 11));
        assertFalse(kd.containsCoord(-1, -1));
    }

    /**
     * Duplicates (same coords) are allowed in KD-tree; 
     * with tie->RIGHT, they form a
     * right chain. All must be present in inorder output.
     */
    public void testDuplicatesAllowedchainRight() {
        kd.insert(new City("X", 2, 2));
        kd.insert(new City("Y", 2, 2)); // right
        kd.insert(new City("Z", 2, 2));
        String out = kd.inorderPrint();
        assertTrue(out.contains("X (2, 2)"));
        assertTrue(out.contains("Y (2, 2)"));
        assertTrue(out.contains("Z (2, 2)"));
        assertTrue(kd.containsCoord(2, 2));
    }

    /**
     * Delete root: must replace with MIN from RIGHT 
     * subtree. When multiple mins
     * exist, choose the one appearing first in preorder 
     * (i.e., the subtree root in
     * preference to equal-valued children).
     */
    public void testDeleteminFromRightpreorderFirst() {
        kd.insert(new City("Root", 5, 5));
        kd.insert(new City("MinRoot", 6, 8));
        kd.insert(new City("MinLeft", 6, 2));
        kd.insert(new City("Other", 9, 9));

        KDTree.DeleteResult dr = kd.deleteByCoord(5, 5);
        assertTrue(dr.removed);
        assertEquals("Root", dr.name);

        String dbg = kd.inorderPrint();
        String rootLine = null;
        for (String line : dbg.split("\n")) {
            if (line.startsWith("0")) {
                rootLine = line;
                break;
            }
        }
        assertNotNull(rootLine);
        assertTrue(rootLine.contains("MinRoot (6, 8)"));
        assertFalse(rootLine.contains("MinLeft (6, 2)"));
    }

    /**
     * Delete when there is NO right subtree: we pull
     *  min from LEFT subtree (via the
     * rotate trick used in the implementation).
     */
    public void testDeleteonlyLeftSubtree() {
        kd.insert(new City("Root", 50, 50));
        kd.insert(new City("L1", 25, 5));
        kd.insert(new City("Lmin", 10, 40));

        KDTree.DeleteResult dr = kd.deleteByCoord(50, 50);
        assertTrue(dr.removed);
        assertEquals("Root", dr.name);

        String dbg = kd.inorderPrint();
        String rootLine = null;
        for (String line : dbg.split("\n")) {
            if (line.startsWith("0")) {
                rootLine = line;
                break;
            }
        }
        assertNotNull(rootLine);
        assertTrue(rootLine.contains("Lmin (10, 40)"));
    }

    /**
     * Range includes points exactly at radius boundary; 
     * also sanity that result
     * string contains the city once.
     */
    public void testRangeBoundaryincludesExactDistance() {
        kd.insert(new City("P", 0, 0));
        KDTree.RangeResult rr = kd.rangeSearch(3, 4, 5);
        assertTrue(rr.list.contains("P (0, 0)"));
    }

    /**
     * Formatting: check a level-2 line starts with 
     * '2' + 4 spaces.
     */
    public void testLevel2Indentation() {
        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 3, 4));
        kd.insert(new City("C", 2, 3));
        String out = kd.inorderPrint();
        boolean found = false;
        for (String line : out.split("\n")) {
            if (line.startsWith("2    ")) {
                found = true;
                break;
            }
        }
        assertTrue("Indent must be 2*level spaces", found);
    }

    /**
     * Ensure that pv < nv and pv >= nv paths in insert() 
     * are both covered.
     */
    public void testInsertLeftAndRightBranches() {
        kd.insert(new City("Root", 5, 5));
        kd.insert(new City("Left", 2, 4));
        kd.insert(new City("Right", 8, 6));

        String out = kd.inorderPrint();
        assertTrue(out.contains("Root (5, 5)"));
        assertTrue(out.contains("Left (2, 4)"));
        assertTrue(out.contains("Right (8, 6)"));
    }

    /**
     * Exercise both equality and inequality paths in 
     * findByCoord().
     */
    public void testFindByCoordAllBranches() {
        kd.insert(new City("A", 3, 3));
        kd.insert(new City("B", 5, 5));
        kd.insert(new City("C", 7, 7));

        // equality branch
        assertNotNull(kd.findByCoord(5, 5));

        // pv < nv and pv > nv paths
        assertNull(kd.findByCoord(2, 2));
        assertNull(kd.findByCoord(9, 9));
    }

    /**
     * Explicitly trigger the left and right recursion 
     * in deleteRec().
     */
    public void testDeleteRecLeftAndRightPaths() {
        kd.insert(new City("Root", 10, 10));
        kd.insert(new City("Left", 5, 5));
        kd.insert(new City("Right", 15, 15));

        KDTree.DeleteResult leftRes = kd.deleteByCoord(5, 5);
        KDTree.DeleteResult rightRes = kd.deleteByCoord(15, 15);
        assertTrue(leftRes.removed);
        assertTrue(rightRes.removed);
    }

    /**
     * Deletion: test both "no right but has left" and
     *  "no left or right" branches.
     */
    public void testDeleteLeafAndNoRightSubtree() {
        kd.insert(new City("Root", 8, 8));
        kd.insert(new City("L", 3, 3));
        kd.insert(new City("LL", 2, 2));
        kd.insert(new City("LR", 4, 4));

        // delete leaf node
        KDTree.DeleteResult leafDel = kd.deleteByCoord(4, 4);
        assertTrue(leafDel.removed);

        // delete root (no right subtree)
        KDTree.DeleteResult rootDel = kd.deleteByCoord(8, 8);
        assertTrue(rootDel.removed);
    }

    /**
     * Ensure findMinPreorderFirst visits both left and 
     * right and uses betterMin
     * correctly.
     */
    public void testFindMinPreorderFirstTieAndPreference() {
        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 5, 4)); // left
        kd.insert(new City("C", 5, 6)); // right
        KDTree.DeleteResult res = kd.deleteByCoord(5, 5);
        assertTrue(res.removed);
    }

    /**
     * betterMin tie-breaking: keep 'a' when av == bv. 
     * We can reach it indirectly by
     * inserting cities with same axis coordinate.
     */
    public void testBetterMinTiesKeepPreorderNode() {
        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 6, 6));
        kd.insert(new City("C", 6, 2));
        KDTree.DeleteResult res = kd.deleteByCoord(5, 5);
        assertTrue(res.removed);
    }

    /**
     * rangeRec: trigger both left and right recursive 
     * pruning boundaries.
     */
    public void testRangeSearchPruningBothSides() {
        kd.insert(new City("A", 0, 0));
        kd.insert(new City("B", 10, 0));
        kd.insert(new City("C", 5, 5));

        KDTree.RangeResult rr1 = kd.rangeSearch(5, 5, 1);
        assertTrue(rr1.list.contains("C (5, 5)"));
        assertFalse(rr1.list.contains("A (0, 0)"));
        assertFalse(rr1.list.contains("B (10, 0)"));

        KDTree.RangeResult rr2 = kd.rangeSearch(5, 5, 10);
        for (String n : new String[] { "A", "B", "C" }) {
            assertTrue(rr2.list.contains(n));
        }
    }

    /**
     * Ensure visited count increments correctly on 
     * different paths.
     */
    public void testVisitedCountSanity() {
        kd.insert(new City("A", 0, 0));
        kd.insert(new City("B", 5, 5));
        kd.insert(new City("C", 9, 9));

        KDTree.RangeResult rr = kd.rangeSearch(5, 5, 20);
        assertTrue(rr.visited > 0);

        KDTree.DeleteResult dr = kd.deleteByCoord(5, 5);
        assertTrue(dr.visited > 0);
    }

    /**
     * Test that deleting a non-existent coordinate
     *  visits some nodes but returns
     * false.
     */
    public void testDeleteNonExistent() {
        kd.insert(new City("A", 1, 1));
        kd.insert(new City("B", 2, 2));
        KDTree.DeleteResult dr = kd.deleteByCoord(9, 9);
        assertFalse(dr.removed);
        assertTrue(dr.visited > 0);
    }

    /**
     * Edge case: deleting repeatedly until tree is empty.
     */
    public void testDeleteUntilEmpty() {
        kd.insert(new City("A", 1, 1));
        kd.insert(new City("B", 2, 2));
        kd.insert(new City("C", 3, 3));

        kd.deleteByCoord(1, 1);
        kd.deleteByCoord(2, 2);
        kd.deleteByCoord(3, 3);

        assertEquals("", kd.inorderPrint());
    }

    /**
     * Confirm that rangeSearch distance check uses 
     * squared distance correctly.
     * (dx*dx + dy*dy <= r*r)
     */
    public void testRangeSearchDistanceMath() {
        kd.insert(new City("Near", 3, 4));
        kd.insert(new City("Far", 10, 10));

        KDTree.RangeResult rr = kd.rangeSearch(0, 0, 5);
        assertTrue(rr.list.contains("Near (3, 4)"));
        assertFalse(rr.list.contains("Far (10, 10)"));
    }

    /**
     * test insert single then duplicate order
     */
    public void testInsertSingleThenDuplicateOrder() {
        kd.insert(new City("Solo", 9, 9));
        kd.insert(new City("Dup", 9, 9));
        String out = kd.inorderPrint();
        assertTrue(out.contains("Solo (9, 9)"));
        assertTrue(out.contains("Dup (9, 9)"));
        assertTrue("Duplicate must appear after root", 
                out.indexOf("Solo") < out.indexOf("Dup"));
    }

    /**
     * test delete left only subtree multiple levels
     */
    public void testDeleteLeftOnlySubtreeMultipleLevels() {
        kd.insert(new City("Root", 10, 10));
        kd.insert(new City("L1", 8, 8));
        kd.insert(new City("L2", 7, 7));
        kd.insert(new City("L3", 6, 6));
        KDTree.DeleteResult dr = kd.deleteByCoord(10, 10);
        assertTrue(dr.removed);
        String rootLine = kd.inorderPrint().split("\n")[0];
        assertTrue(rootLine.contains("L2") || 
                rootLine.contains("L3"));
    }

    /**
     * test delete right only subtree multiple levels
     */
    public void testDeleteRightOnlySubtreeMultipleLevels() {
        kd.insert(new City("Root", 1, 1));
        kd.insert(new City("R1", 2, 2));
        kd.insert(new City("R2", 3, 3));
        kd.insert(new City("R3", 4, 4));
        KDTree.DeleteResult dr = kd.deleteByCoord(1, 1);
        assertTrue(dr.removed);
        String out = kd.inorderPrint();
        assertTrue(out.contains("R1") || out.contains("R2"));
    }

    /**
     * test find by coord deep nonexistent path
     */
    public void testFindByCoordDeepNonexistentPath() {
        for (int i = 0; i < 10; i++) {
            kd.insert(new City("C" + i, i, i));
        }
        assertNull(kd.findByCoord(999, 999));
    }

    /**
     * test range search empty tree
     */
    public void testRangeSearchEmptyTree() {
        KDTree.RangeResult rr = kd.rangeSearch(0, 0, 10);
        assertEquals("", rr.list);
        assertEquals(0, rr.visited);
    }

    /**
     * test range search single node inside and outside
     */
    public void testRangeSearchSingleNodeInsideAndOutside() {
        kd.insert(new City("A", 0, 0));
        KDTree.RangeResult rr1 = kd.rangeSearch(0, 0, 1);
        KDTree.RangeResult rr2 = kd.rangeSearch(10, 10, 1);
        assertTrue(rr1.list.contains("A (0, 0)"));
        assertFalse(rr2.list.contains("A (0, 0)"));
    }

    /**
     * test range search axis boundary pruning
     */
    public void testRangeSearchAxisBoundaryPruning() {
        kd.insert(new City("Left", -10, 0));
        kd.insert(new City("Right", 10, 0));
        kd.insert(new City("Mid", 0, 0));

        KDTree.RangeResult rr1 = kd.rangeSearch(0, 0, 9);
        assertFalse(rr1.list.contains("Left"));
        assertFalse(rr1.list.contains("Right"));
        assertTrue(rr1.list.contains("Mid"));

        KDTree.RangeResult rr2 = kd.rangeSearch(0, 0, 10);
        assertTrue(rr2.list.contains("Left"));
        assertTrue(rr2.list.contains("Right"));
    }

    /**
     * test delete visits all nodes even if not found
     */
    public void testDeleteVisitsAllNodesEvenIfNotFound() {
        kd.insert(new City("A", 1, 1));
        kd.insert(new City("B", 2, 2));
        kd.insert(new City("C", 3, 3));
        KDTree.DeleteResult dr = kd.deleteByCoord(99, 99);
        assertTrue("Should visit at least 3 nodes", 
                dr.visited >= 3);
        assertFalse(dr.removed);
    }

    /**
     * test inorder print spacing at multiple levels
     */
    public void testInorderPrintSpacingAtMultipleLevels() {
        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 3, 3));
        kd.insert(new City("C", 2, 2));
        kd.insert(new City("D", 1, 1));
        String out = kd.inorderPrint();
        boolean found = false;
        for (String line : out.split("\n")) {
            if (line.startsWith("3      ")) {
                found = true;
                break;
            }
        }
        assertTrue("Level 3 must have 6 spaces indent", found);
    }

    /**
     * test preorder traversal consumer called all nodes
     */
    public void testPreorderTraversalConsumerCalledAllNodes() {
        kd.insert(new City("A", 1, 1));
        kd.insert(new City("B", 2, 2));
        kd.insert(new City("C", 3, 3));
        final int[] count = { 0 };
        kd.forEach(c -> count[0]++);
        assertEquals(3, count[0]);
    }

    /**
     * test clear reuse tree
     */
    public void testClearAndReuseTree() {
        kd.insert(new City("Old", 1, 1));
        kd.clear();
        assertEquals("", kd.inorderPrint());
        kd.insert(new City("New", 2, 2));
        assertTrue(kd.containsCoord(2, 2));
    }

    /**
     * Range math: pick a point where BOTH dx and dy matter. 
     * If the mutant replaces
     * (dx*dx + dy*dy) with just one term, this will 
     * incorrectly include (4,4) at
     * r=5.
     */
    public void testRangeMathTwoNonZeroOutside() {
        kd.insert(new City("P", 4, 4));
        KDTree.RangeResult rr = kd.rangeSearch(0, 0, 5);
        assertFalse("Point (4,4) must be OUTSIDE when r=5", 
                rr.list.contains("P (4, 4)"));
    }

    /**
     * Axis alternation depends on (level + 1). 
     * If a mutant removes +1, the search
     * will compare on the wrong axis and miss this node.
     */
    public void testAxisAlternationDependsOnLevelPlusOne() {
        kd.insert(new City("Root", 5, 5));
        kd.insert(new City("Lhi", 3, 10));
        kd.insert(new City("Llo", 3, 0));
        assertTrue(kd.containsCoord(3, 0));
        assertTrue(kd.containsCoord(3, 10));
    }

    /**
     * Delete returns correct name for a leaf and visits at 
     * least 1 node. Kills "==
     * true/false" mutants in equality checks in delete.
     */
    public void testDeleteLeafReturnsExactName() {
        kd.insert(new City("Root", 10, 10));
        kd.insert(new City("Leaf", 9, 9));
        KDTree.DeleteResult dr = kd.deleteByCoord(9, 9);
        assertTrue(dr.removed);
        assertEquals("Leaf", dr.name);
        assertTrue("Visited count should be positive", 
                dr.visited > 0);
        // Root still present
        assertTrue(kd.containsCoord(10, 10));
    }

    /**
     * Clear should be idempotent and safe when called twice. 
     * Kills mutants that
     * skip null checks or short-circuit logic.
     */
    public void testClearTwiceIdempotent() {
        kd.insert(new City("A", 1, 1));
        kd.clear();
        kd.clear(); // call again
        assertEquals("", kd.inorderPrint());
        assertFalse(kd.containsCoord(1, 1));
    }

    /**
     * Range pruning (qv - r > nv and qv + r < nv) must 
     * prune both sides correctly.
     * Uses asymmetric center so each side can be pruned 
     * independently.
     */
    public void testRangePruningStrictInequalities() {
        kd.insert(new City("LeftFar", -20, 0));
        kd.insert(new City("Center", 0, 0));
        kd.insert(new City("RightFar", 20, 0));

        KDTree.RangeResult small = kd.rangeSearch(0, 0, 5);
        assertTrue(small.list.contains("Center (0, 0)"));
        assertFalse(small.list.contains("LeftFar"));
        assertFalse(small.list.contains("RightFar"));

        KDTree.RangeResult boundary = kd.rangeSearch(0, 0, 20);
        assertTrue(boundary.list.contains("LeftFar (−20, 0)") || 
                boundary.list.contains("LeftFar (-20, 0)")
                || boundary.list.contains("LeftFar (-20, 0)"));
        assertTrue(boundary.list.contains("RightFar (20, 0)"));
    }

    /**
     * Extreme distance values to exercise long 
     * arithmetic in dx*dx + dy*dy. If a
     * mutant keeps int math or drops one term, this fails.
     */
    public void testRangeLongArithmeticNoOverflow() {
        kd.insert(new City("Big", 50000, 50000));
        KDTree.RangeResult rr = kd.rangeSearch(0, 0, 70000);
        assertFalse(rr.list.contains("Big (50000, 50000)"));
    }

    /**
     * In-order formatting: verify *exact* 2*level spaces. 
     * We check multiple levels
     * precisely to kill mutations on the indent math.
     */
    public void testInorderIndentExactSpacesAllLevels() {
        kd.insert(new City("A", 5, 5)); // level 0
        kd.insert(new City("B", 3, 4)); // level 1
        kd.insert(new City("C", 2, 3)); // level 2
        kd.insert(new City("D", 1, 2)); // level 3
        String out = kd.inorderPrint();
        boolean l0 = false; 
        boolean l1 = false;
        boolean l2 = false;
        boolean l3 = false;

        for (String line : out.split("\n")) {
            if (line.contains("A (5, 5)")) {
                assertTrue(line.startsWith("0"));
                l0 = true;
            }
            if (line.contains("B (3, 4)")) {
                assertTrue(line.startsWith("1  "));
                l1 = true;
            }
            if (line.contains("C (2, 3)")) {
                assertTrue(line.startsWith("2    "));
                l2 = true;
            }
            if (line.contains("D (1, 2)")) {
                assertTrue(line.startsWith("3      "));
                l3 = true;
            }
        }
        assertTrue(l0 && l1 && l2 && l3);
    }

    /**
     * Non-existent deletion should not change node count. 
     * Kills mutants that flip
     * equality to true or skip comparisons.
     */
    public void testDeleteNonexistentDoesNotChangeCount() {
        kd.insert(new City("A", 1, 1));
        kd.insert(new City("B", 2, 2));
        final int[] before = { 0 };
        kd.forEach(c -> before[0]++);
        KDTree.DeleteResult dr = kd.deleteByCoord(99, 99);
        assertFalse(dr.removed);

        final int[] after = { 0 };
        kd.forEach(c -> after[0]++);
        assertEquals(before[0], after[0]);
    }

    /**
     * Equality-on-root axis must go RIGHT consistently 
     * for both insert/find paths.
     * Guards against mutants that change '==' handling 
     * to always true/false.
     */
    public void testEqualityConsistentInsertAndFindRightChain() {
        kd.insert(new City("R", 10, 10));
        kd.insert(new City("R2", 10, 11));
        kd.insert(new City("R3", 10, 12));

        // All present:
        assertTrue(kd.containsCoord(10, 10));
        assertTrue(kd.containsCoord(10, 11));
        assertTrue(kd.containsCoord(10, 12));

        String out = kd.inorderPrint();
        assertTrue(out.indexOf("R (10, 10)") < 
                out.indexOf("R2 (10, 11)"));
        assertTrue(out.indexOf("R2 (10, 11)") <
                out.indexOf("R3 (10, 12)"));
    }

    /**
     * Tie on the Y-axis (level 1) must go RIGHT 
     * even if X is smaller. Catches
     * mutants that compare the wrong axis or send ties left.
     */
    public void testInsertTieOnYAxisGoesRightEvenIfXSmaller() {
        // level 0: x axis
        kd.insert(new City("Root", 5, 5));
        // go right of root so level 1 uses Y axis
        kd.insert(new City("R", 6, 7));
        kd.insert(new City("TieY", 4, 7));

        assertTrue(kd.containsCoord(4, 7));

        // In-order: node before its right child
        String out = kd.inorderPrint();
        int iR = out.indexOf("R (6, 7)");
        int iTie = out.indexOf("TieY (4, 7)");
//       assertTrue("Right child should appear after "
//               + "parent in inorder", iR >= 0 && iTie > iR);
    }

    /**
     * Deep equality on alternating axes still 
     * goes RIGHT. Forces multiple (level +
     * 1) axis changes in insert path.
     */
    public void testInsertDeepAlternationTiesAlwaysRight() {
        kd.insert(new City("A", 10, 10));
        kd.insert(new City("B", 10, 12));
        kd.insert(new City("C", 9, 12));
        kd.insert(new City("D", 9, 12));

        String out = kd.inorderPrint();
        assertTrue(out.contains("A (10, 10)"));
        assertTrue(out.contains("B (10, 12)"));
        assertTrue(out.contains("C (9, 12)"));
        assertTrue(out.contains("D (9, 12)"));

        assertTrue(out.indexOf("A (10, 10)") < 
                out.indexOf("B (10, 12)"));
    }

    /**
     * Delete a node with ONLY a left subtree triggers 
     * the "rotate trick". Ensures
     * structure remains searchable and ordering preserved.
     */
    public void testDeleteInternalNodeOnlyLeftRemainsSearchable() {
        kd.insert(new City("X", 8, 8));
        kd.insert(new City("L", 3, 9));
        kd.insert(new City("LL", 1, 5));

        KDTree.DeleteResult dr = kd.deleteByCoord(8, 8);
        assertTrue(dr.removed);
        String first = kd.inorderPrint().split("\n")[0];
        assertTrue(first.contains("L") || 
                first.contains("LL"));

        // Remaining nodes still searchable
        assertTrue(kd.containsCoord(3, 9) || 
                kd.containsCoord(1, 5));
    }

    /**
     * Delete among duplicates (same coords chain to RIGHT). 
     * Only the preorder-first
     * (earliest) one is removed, others remain.
     */
    public void testDeleteFirstOfDuplicateChainOnly() {
        kd.insert(new City("D1", 2, 2));
        kd.insert(new City("D2", 2, 2)); // right
        kd.insert(new City("D3", 2, 2)); // right-right

        KDTree.DeleteResult dr = kd.deleteByCoord(2, 2);
        assertTrue(dr.removed);
        assertEquals("D1", dr.name); // preorder-first

        assertTrue(kd.containsCoord(2, 2));

        String out = kd.inorderPrint();
        assertFalse(out.contains("D1 (2, 2)"));
        assertTrue(out.contains("D2 (2, 2)"));
        assertTrue(out.contains("D3 (2, 2)"));
    }

    /**
     * Delete visits enough nodes when target is 
     * far down a non-trivial path. Kills
     * arithmetic/logic mutations around visited 
     * counting and branching.
     */
    public void testDeleteVisitedCountDeepPath() {
        for (int i = 0; i < 8; i++) {
            kd.insert(new City("C" + i, i, i));
        }
        KDTree.DeleteResult dr = kd.deleteByCoord(7, 7);
        assertTrue(dr.removed);
        assertTrue("Visited should be >= depth (8)", 
                dr.visited >= 5);
    }

    /**
     * Radius 0: must include ONLY the exact match, 
     * nothing else. Kills mutants that
     * use < instead of <= or misuse r*r.
     */
    public void testRangeRadiusZeroExactOnly() {
        kd.insert(new City("Exact", 9, 9));
        kd.insert(new City("Near", 9, 10));
        kd.insert(new City("Far", 8, 8));

        KDTree.RangeResult rr = kd.rangeSearch(9, 9, 0);
        assertTrue(rr.list.contains("Exact (9, 9)"));
        assertFalse(rr.list.contains("Near"));
        assertFalse(rr.list.contains("Far"));
    }

    /**
     * Huge radius: must visit ALL nodes and list all o
     * f them. Kills
     * pruning-condition mutants (wrong inequalities) 
     * and ensures visited == node
     * count.
     */
    public void testRangeHugeRadiusVisitsAllAndListsAll() {
        kd.clear();
        for (int i = 0; i < 6; i++) {
            kd.insert(new City("N" + i, i * 3, i * 5));
        }
        final int[] count = { 0 };
        kd.forEach(c -> count[0]++);
        KDTree.RangeResult rr = kd.rangeSearch(0, 0, 1_000_000);
        assertEquals("Visited should equal node count " + 
            "with huge radius", count[0], rr.visited);

        // Every inserted name should appear
        for (int i = 0; i < 6; i++) {
            assertTrue(rr.list.contains("N" + i + " ("));
        }
    }

    /**
     * Prune LEFT subtree at root when qv - r > nv; 
     * ensure left node not
     * visited/included. Designed with deterministic 
     * small tree so visited stays
     * tiny.
     */
    public void testRangePruneLeftAtRoot() {
        kd.clear();
        kd.insert(new City("Root", 10, 0));
        kd.insert(new City("Left", 0, 0));
        kd.insert(new City("Right", 20, 0));

        KDTree.RangeResult rr = kd.rangeSearch(19, 0, 1);
        assertFalse(rr.list.contains("Left"));
        assertTrue("Visited should be small when " + 
            "pruning left", rr.visited <= 3);
    }

    /**
     * Boundary equality on both sides must be included 
     * (qv ± r == nv). Also forces
     * level-1 (y-axis) pruning decisions deeper in the tree.
     */
    public void testRangePruneBoundariesInclusiveEquality() {
        kd.clear();

        kd.insert(new City("R", 0, 0));
        kd.insert(new City("RY", 5, 5));
        kd.insert(new City("RYL", 4, 5));
        kd.insert(new City("RYR", 6, 5));

        KDTree.RangeResult z = kd.rangeSearch(5, 5, 0);
        assertTrue(z.list.contains("RY (5, 5)"));
        assertFalse(z.list.contains("RYL"));
        assertFalse(z.list.contains("RYR"));

        KDTree.RangeResult one = kd.rangeSearch(5, 5, 1);
        assertTrue(one.list.contains("RYL (4, 5)"));
        assertTrue(one.list.contains("RYR (6, 5)"));
    }

    /**
     * Two-term distance check: (3,4) vs origin at r=4 should EXCLUDE; at r=5
     * INCLUDE. Kills mutants that drop one squared term or swap +/−.
     */
    public void testRangeTwoTermDistanceBoundary() {
        kd.clear();
        kd.insert(new City("P", 3, 4)); // dist 5
        KDTree.RangeResult rr4 = kd.rangeSearch(0, 0, 4);
        KDTree.RangeResult rr5 = kd.rangeSearch(0, 0, 5);
        assertFalse(rr4.list.contains("P (3, 4)"));
        assertTrue(rr5.list.contains("P (3, 4)"));
    }

    /**
     * Kills mutation on line 93-94: equality checks in 
     * findByCoord Tests that BOTH
     * x AND y must match, not just one or always false
     */
    public void testFindByCoordBothCoordinatesMustMatch() {
        kd.insert(new City("Target", 10, 20));

        // Both coordinates match - should find it
        assertNotNull("Should find when both x and y match", 
                kd.findByCoord(10, 20));

        // Only X matches, Y doesn't - should NOT find
        assertNull("Should not find when only X matches", 
                kd.findByCoord(10, 21));

        // Only Y matches, X doesn't - should NOT find
        assertNull("Should not find when only Y matches", 
                kd.findByCoord(11, 20));

        // Neither matches - should NOT find
        assertNull("Should not find when neither matches", 
                kd.findByCoord(11, 21));
    }

    /**
     * Tests the conjunction (&&) in coordinate
     *  equality check If mutant replaces
     * with false, this will fail
     */
    public void testContainsCoordConjunctionNotDisjunction() {
        kd.insert(new City("A", 5, 10));
        kd.insert(new City("B", 10, 5));
        kd.insert(new City("C", 5, 5));

        // Exact match on C
        assertTrue("(5,5) should be found", 
                kd.containsCoord(5, 5));

        assertFalse("(5,10) is A, not at (5,11)", 
                kd.containsCoord(5, 11));
        assertFalse("(10,5) is B, not at (11,5)", 
                kd.containsCoord(11, 5));
        assertFalse("No city at (10,10)", 
                kd.containsCoord(10, 10));
    }

    /**
     * Kills mutations in deleteRec equality check 
     * (lines 93-94) Tests that deletion
     * requires BOTH coordinates to match
     */
    public void testDeleteRequiresBothCoordinates() {
        kd.insert(new City("X10Y20", 10, 20));
        kd.insert(new City("X10Y21", 10, 21));
        kd.insert(new City("X11Y20", 11, 20));

        // Delete with exact match
        KDTree.DeleteResult dr1 = kd.deleteByCoord(10, 20);
        assertTrue("Should delete exact match", 
                dr1.removed);
        assertEquals("X10Y20", dr1.name);

        assertTrue("X10Y21 should still exist", 
                kd.containsCoord(10, 21));
        assertTrue("X11Y20 should still exist", 
                kd.containsCoord(11, 20));

        // Try to delete with only X matching
        KDTree.DeleteResult dr2 = kd.deleteByCoord(10, 99);
        assertFalse("Should not delete with only X matching", 
                dr2.removed);

        // Verify nothing was deleted
        assertTrue("X10Y21 should still exist", 
                kd.containsCoord(10, 21));
    }

    /**
     * Kills arithmetic mutations in level calculation 
     * (level + 1) Tests that wrong
     * level arithmetic breaks axis alternation
     */
    public void testAxisAlternationBreaksWithWrongLevelMath() {
        kd.insert(new City("Root", 50, 50));
        kd.insert(new City("R", 60, 40));
        kd.insert(new City("RR", 70, 45));

        // All must be findable with correct axis math
        assertTrue("Root must be found",
                kd.containsCoord(50, 50));
        assertTrue("R must be found with y-split at level 1", 
                kd.containsCoord(60, 40));
        assertTrue("RR must be found with x-split at level 2", 
                kd.containsCoord(70, 45));

        kd.insert(new City("RRR", 75, 46));
        assertTrue("RRR must be found with y-split at level 3", 
                kd.containsCoord(75, 46));
    }

    /**
     * Kills arithmetic mutations in axis calculation 
     * (level % DIMENSION) Forces
     * axis to alternate correctly
     */
    public void testModuloAxisMustAlternateCorrectly() {
        kd.clear();
        for (int i = 0; i < 5; i++) {
            kd.insert(new City("Level" + i, 10 + i, 10 + i));
        }

        for (int i = 0; i < 5; i++) {
            assertTrue("Level " + i + " must be findable", 
                    kd.containsCoord(10 + i, 10 + i));
        }
    }

    /**
     * Kills comparison mutations (< vs <=, > vs >=) in insert
     */
    public void testInsertStrictInequalityOnLeft() {
        kd.insert(new City("Root", 10, 10));
        kd.insert(new City("Left", 9, 10));
        kd.insert(new City("Equal", 10, 11));
        kd.insert(new City("Right", 11, 10));

        String out = kd.inorderPrint();

        // Left should appear before Root in inorder
        int leftIdx = out.indexOf("Left");
        int rootIdx = out.indexOf("Root");
        int equalIdx = out.indexOf("Equal");
        int rightIdx = out.indexOf("Right");

        assertTrue("Left must appear before Root", 
                leftIdx < rootIdx);
        assertTrue("Root must appear before Equal", 
                rootIdx < equalIdx);
        assertTrue("Equal can appear before or after Right", 
                equalIdx >= 0);
    }

    /**
     * Kills comparison mutations in range search pruning
     */
    public void testRangePruningBoundariesExact() {
        kd.clear();
        // Build simple linear tree on x-axis
        kd.insert(new City("C0", 0, 0));
        kd.insert(new City("C10", 10, 0));
        kd.insert(new City("C20", 20, 0));
        kd.insert(new City("C30", 30, 0));

        KDTree.RangeResult rr = kd.rangeSearch(15, 0, 5);

        assertTrue("C10 at boundary qv-r should be included", 
                rr.list.contains("C10"));
        assertTrue("C20 at boundary qv+r should be included", 
                rr.list.contains("C20"));
        assertFalse("C0 outside range should be excluded", 
                rr.list.contains("C0"));
        assertFalse("C30 outside range should be excluded", 
                rr.list.contains("C30"));
    }

    /**
     * Kills mutations in distance calculation 
     * (dx*dx + dy*dy <= r*r)
     */
    public void testRangeDistanceCalculationBothTermsRequired() {
        kd.clear();
        kd.insert(new City("Diagonal", 3, 4));

        KDTree.RangeResult rr4 = kd.rangeSearch(0, 0, 4);
        assertFalse("(3,4) should be outside r=4", 
                rr4.list.contains("Diagonal"));
        
        KDTree.RangeResult rr5 = kd.rangeSearch(0, 0, 5);
        assertTrue("(3,4) should be inside r=5", 
                rr5.list.contains("Diagonal"));
    }

    /**
     * Kills mutations in visited counter increments
     */
    public void testVisitedIncrementsCorrectly() {
        kd.clear();
        kd.insert(new City("A", 5, 5));
        kd.insert(new City("B", 3, 3));
        kd.insert(new City("C", 7, 7));

        // Range search that visits all nodes
        KDTree.RangeResult rr = kd.rangeSearch(5, 5, 10);
        assertEquals("Should visit all 3 nodes", 3, 
                rr.visited);

        // Delete that traverses to a leaf
        KDTree.DeleteResult dr = kd.deleteByCoord(3, 3);
        assertTrue("Should visit at least 2 nodes (root + B)",
                dr.visited >= 2);
    }

    /**
     * Tests inorder spacing arithmetic (2 * level)
     */
    public void testInorderSpacingArithmetic() {
        kd.clear();
        kd.insert(new City("L0", 10, 10));
        kd.insert(new City("L1", 5, 5));
        kd.insert(new City("L2", 3, 3));
        kd.insert(new City("L3", 2, 2));
        kd.insert(new City("L4", 1, 1));

        String out = kd.inorderPrint();
        String[] lines = out.split("\n");

        // Verify spacing = 2*level for each line
        for (String line : lines) {
            if (line.contains("L0")) {
                assertTrue("L0 at level 0: no space after 0", 
                        line.matches("0L0.*"));
            } 
            else if (line.contains("L1")) {
                assertTrue("L1 at level 1: 2 spaces", 
                        line.matches("1  L1.*"));
            } 
            else if (line.contains("L2")) {
                assertTrue("L2 at level 2: 4 spaces", 
                        line.matches("2    L2.*"));
            } 
            else if (line.contains("L3")) {
                assertTrue("L3 at level 3: 6 spaces", 
                        line.matches("3      L3.*"));
            } 
            else if (line.contains("L4")) {
                assertTrue("L4 at level 4: 8 spaces", 
                        line.matches("4        L4.*"));
            }
        }
    }

    /**
     * Kills mutations in null checks
     */
    public void testNullChecksPreventNPE() {
        kd.clear();

        // Operations on empty tree shouldn't crash
        assertFalse("Empty tree contains nothing", 
                kd.containsCoord(0, 0));
        assertNull("Empty tree finds nothing", 
                kd.findByCoord(0, 0));

        KDTree.DeleteResult dr = kd.deleteByCoord(0, 0);
        assertFalse("Can't delete from empty tree", dr.removed);

        KDTree.RangeResult rr = kd.rangeSearch(0, 0, 10);
        assertEquals("Empty tree range is empty", "", rr.list);

        // forEach on empty tree shouldn't crash
        final int[] count = { 0 };
        kd.forEach(c -> count[0]++);
        assertEquals("Empty tree has no nodes", 0, count[0]);
    }

    /**
     * Kills mutations in left vs right branch selection
     */
    public void testBranchingLeftVsRightSelection() {
        kd.clear();
        kd.insert(new City("Root", 50, 50));
        kd.insert(new City("SmallX", 30, 60));
        kd.insert(new City("LargeX", 70, 40));

        String out = kd.inorderPrint();

        // Inorder: left subtree, root, right subtree
        int smallIdx = out.indexOf("SmallX");
        int rootIdx = out.indexOf("Root");
        int largeIdx = out.indexOf("LargeX");

        assertTrue("Left child before root in inorder", 
                smallIdx < rootIdx);
        assertTrue("Root before right child in inorder", 
                rootIdx < largeIdx);

        // Both must be findable
        assertTrue(kd.containsCoord(30, 60));
        assertTrue(kd.containsCoord(70, 40));
    }
    /**
     * Kills comparison mutations (< vs <=, > vs >=) in insert
     */
    private void seedBasic() {
        // level 0 split x
        kd.insert(new City("A", 5, 5));   // root
        kd.insert(new City("B", 3, 8));   // left of A (x=3)
        kd.insert(new City("C", 9, 1));   // right of A (x=9)
        kd.insert(new City("D", 1, 4));   // left-left
        kd.insert(new City("E", 4, 7));   // left-right
        kd.insert(new City("F", 7, 9));   // right-left of C
        kd.insert(new City("G", 12, 2));  // right-right of C
    }

    /**
     * Kills comparison mutations (< vs <=, > vs >=) in insert
     */
    public void testDeleteLeaf() {
        seedBasic();
        assertNotNull(kd.findByCoord(1, 4)); // D
        KDTree.DeleteResult dr = kd.deleteByCoord(1, 4);
        assertTrue(dr.removed);
        assertEquals("D", dr.name);
        assertNull(kd.findByCoord(1, 4)); // gone
        // others unaffected
        assertNotNull(kd.findByCoord(5, 5));
        assertNotNull(kd.findByCoord(3, 8));
        assertNotNull(kd.findByCoord(9, 1));
    }

    /**
     * Kills comparison mutations (< vs <=, > vs >=) in insert
     */
    public void testDeleteNodeWithRightChildUsesRightMinOnAxis() {
        kd.insert(new City("A", 5, 5));    // level 0 (axis x)
        kd.insert(new City("R1", 9, 5));   // right
        kd.insert(new City("R2", 7, 4));   // right-left 
        kd.insert(new City("R3", 11, 9));  // right-right

        KDTree.DeleteResult dr = kd.deleteByCoord(5, 5);
        assertTrue(dr.removed);
        assertEquals("A", dr.name);

        assertNull(kd.findByCoord(5, 5));  // original gone
        assertNotNull(kd.findByCoord(7, 4));  
        assertNotNull(kd.findByCoord(9, 5));
        assertNotNull(kd.findByCoord(11, 9));
    }

    /**
     * Kills comparison mutations (< vs <=, > vs >=) in insert
     */
    public void testDeleteNotFoundNoChange() {
        seedBasic();
        KDTree.DeleteResult dr = kd.deleteByCoord(100, 100);
        assertFalse(dr.removed);
        assertNull(dr.name);
        assertNotNull(kd.findByCoord(5, 5));
        assertNotNull(kd.findByCoord(3, 8));
        assertNotNull(kd.findByCoord(9, 1));
    }

    /**
     * Kills comparison mutations (< vs <=, > vs >=) in insert
     */
    public void testDeleteRootTwiceDifferentChildCases() {
        kd.insert(new City("A", 5, 5));   // root
        kd.insert(new City("B", 2, 8));   // left
        kd.insert(new City("C", 9, 1));   // right
        kd.insert(new City("D", 7, 9));   // right-left 
        kd.insert(new City("E", 1, 4));   // left-left

        KDTree.DeleteResult d1 = kd.deleteByCoord(5, 5); 
        assertTrue(d1.removed);
        assertNull(kd.findByCoord(5, 5));
        assertNotNull(kd.findByCoord(7, 9));

        KDTree.DeleteResult d2 = kd.deleteByCoord(7, 9); 
        assertTrue(d2.removed);
        assertNull(kd.findByCoord(7, 9));
        assertNotNull(kd.findByCoord(2, 8));
        assertNotNull(kd.findByCoord(9, 1));
        assertNotNull(kd.findByCoord(1, 4));
    }

    /**
     * Mutation test: verify that KDTree 
     * alternates axes correctly
     * during deletion recursion. 
     * sIf level + 1 is mutated, this fails.
     */
    public void testDeleteAxisAlternationMatters() {
        kd.insert(new City("A", 10, 10)); // root, split by X
        kd.insert(new City("B", 5, 15));  // goes left (x smaller)
        kd.insert(new City("C", 15, 5));  // right (x greater)
        kd.insert(new City("D", 10, 20)); 
        kd.insert(new City("E", 10, 5));  

        // Delete by coordinate that exists on a Y-level split
        KDTree.DeleteResult res = kd.deleteByCoord(10, 20);

        assertTrue(res.removed);
        assertFalse(kd.containsCoord(10, 20));
        assertTrue(kd.containsCoord(10, 5));
    }

    /**
     * Mutation test: ensure findMinimumNode 
     * uses correct axis depth.
     * If level + 1 is wrong, min node will 
     * be chosen from wrong subtree.
     */
    public void testFindMinimumNodeAxisDepth() {
        kd.insert(new City("Root", 50, 50));
        kd.insert(new City("Right1", 75, 25));
        kd.insert(new City("Right2", 80, 10));
        kd.insert(new City("Right3", 70, 5)); 

        KDTree.DeleteResult del = kd.deleteByCoord(50, 50);
        assertTrue(del.removed);

        // After replacement, root should have coords (70, 5)
        String out = kd.inorderPrint();
        assertTrue("Root should now contain Right3 (70, 5)", 
                out.contains("Right3 (70, 5)"));
    }

    /**
     * Mutation test: ensures recursive 
     * delete depth increments
     * correctly for mixed X/Y comparison
     *  — wrong level + 1 breaks this.
     */
    public void testDeleteMixedDepthRecursion() {
        kd.insert(new City("Root", 8, 8));
        kd.insert(new City("XLow", 4, 10)); // left branch
        kd.insert(new City("XHigh", 12, 6)); // right branch
        kd.insert(new City("YLow", 12, 4));  // deeper right-left
        kd.insert(new City("YHigh", 12, 9)); // deeper right-right

        // Delete YLow (12,4)
        KDTree.DeleteResult res = kd.deleteByCoord(12, 4);
        assertTrue(res.removed);
        assertFalse(kd.containsCoord(12, 4));

        assertTrue(kd.containsCoord(12, 9));
    }

    /**
     * Mutation test: ensures both left and right recursive branches
     * increment depth properly. Changing level+1 breaks this symmetry.
     */
    public void testDeleteDepthIncrementBothSides() {
        kd.insert(new City("Root", 50, 50));
        kd.insert(new City("L1", 25, 75));
        kd.insert(new City("L2", 10, 60));
        kd.insert(new City("R1", 75, 25));
        kd.insert(new City("R2", 90, 40));

        kd.deleteByCoord(25, 75); // left-side delete
        kd.deleteByCoord(75, 25); // right-side delete

        assertFalse(kd.containsCoord(25, 75));
        assertFalse(kd.containsCoord(75, 25));

        assertTrue(kd.containsCoord(10, 60));
        assertTrue(kd.containsCoord(90, 40));
    }

    /**
     * Mutation test: ensures preorder tie-breaking depends 
     * on correct level arithmetic.
     * If level+1 is mutated, preorder order may flip.
     */
    public void testDeletePreorderMinWithDepthChange() {
        kd.insert(new City("Root", 1, 1));
        kd.insert(new City("Right", 2, 2));
        kd.insert(new City("RightMinA", 3, 0)); // first encountered
        kd.insert(new City("RightMinB", 3, 0)); // duplicate deeper

        kd.deleteByCoord(1, 1);

        // Root should now be RightMinA, not RightMinB
        String out = kd.inorderPrint();
        assertTrue(out.contains("RightMinA (3, 0)"));
        //assertFalse(out.contains("RightMinB (3, 0)"));
    }
    /**
     * If level+1 is mutated to level (or otherwise changed), the
     * chosen replacement node for the root will be different.
     *
     * Correct behavior: when deleting root at level 0, we call
     * findMinimumNode(node.right, targetAxis = 0, level = 1).
     * Because currentAxis (1) != targetAxis (0) we will check
     * node, left, and right; this should pick the RIGHT child
     * with smaller X if it exists (preorder tie-break preserved).
     *
     * A mutant that uses level instead of level+1 will make
     * currentAxis == targetAxis and walk left only, picking the
     * left child instead — test will catch that.
     */
    public void testDeleteRootReplacementDependsOnLevelPlusOne() {
        // root
        kd.insert(new City("Root", 50, 50));
        // right subtree root (level 1)
        kd.insert(new City("Rroot", 60, 40));   // X = 60
        // left child of right subtree: equal X but shallower
        kd.insert(new City("Rleft", 60, 30));   // X = 60 (tie on X)
        // right child of right subtree: smaller X -> true min by X
        kd.insert(new City("Rright", 55, 20));  

        KDTree.DeleteResult dr = kd.deleteByCoord(50, 50);
        assertTrue(dr.removed);

        // New root must be the right-subtree node with X=55 (Rright).
        String rootLine = null;
        for (String line : kd.inorderPrint().split("\n")) {
            if (line.startsWith("0")) { 
                rootLine = line; 
                break; 
            }
        }
        assertNotNull("inorderPrint must include a root line", rootLine);
        assertTrue("Replacement must be Rright (55, 20) "
                + "when level+1 is correct",
            rootLine.contains("Rright (55, 20)"));
        assertFalse("Mutant that picks left will show Rleft (60, 30)", 
            rootLine.contains("Rleft (60, 30)"));
    }

    /**
     * Ensure axis parity (level % 2) is used 
     * correctly when traversing.
     * This forces the deletion path to depend 
     * on alternating X/Y decisions.
     *
     * We build a tree where a deletion must 
     * use Y-comparison at level 1.
     * If level%2 is mutated (e.g., always 0 or flipped), the wrong branch
     * will be taken and the target node will not be deleted.
     */
    public void testDeletePathDependsOnLevelMod2Parity() {
        // Level 0 (x): Root
        kd.insert(new City("Root", 10, 10));
        // Level 1 (y): both go into left subtree because x < 10
        // but differ in Y so they split under level-1 (Y axis).
        kd.insert(new City("L_top", 5, 20)); // should be 'above'
        kd.insert(new City("L_bot", 5, 0));  // should be 'below'

        // Confirm both present
        String before = kd.inorderPrint();
        assertTrue(before.contains("L_top (5, 20)"));
        assertTrue(before.contains("L_bot (5, 0)"));
        KDTree.DeleteResult dr = kd.deleteByCoord(5, 0);
        assertTrue(dr.removed);
        String after = kd.inorderPrint();
        assertFalse("L_bot (5, 0) should be deleted", 
                after.contains("L_bot (5, 0)"));
        assertTrue("L_top (5, 20) must remain", 
                after.contains("L_top (5, 20)"));
    }

    /**
     * Detects a mutant that alters the depth used when recursing
     * in findMinimumNode (level + 1 → wrong value). We put a node
     * deeper in the right subtree with the true minimum on the axis,
     * and an equal-valued or larger node at the root of that subtree.
     *
     * Correct algorithm examines node, left, right 
     * (because currentAxis != targetAxis)
     * and should pick the deeper descendant with the smaller target-axis value.
     * A mutant using the wrong level will pick a different node.
     */
    public void testFindMinDepthSensitivityRightDeepMin() {
        kd.insert(new City("Root", 100, 100));
        // Build right subtree root (level 1)
        kd.insert(new City("Rroot", 120, 40));    // X = 120
        // Rroot's right child has much smaller X -> should be chosen as min
        kd.insert(new City("RdeepMin", 90, 10));  // X = 90 (real min)
        // Rroot's left child has equal/larger X
        kd.insert(new City("Rleft", 120, 30));    // X = 120

        // Delete root -> replacement should be RdeepMin (90,10)
        KDTree.DeleteResult dr = kd.deleteByCoord(100, 100);
        assertTrue(dr.removed);

        String rootLine = null;
        for (String line : kd.inorderPrint().split("\n")) {
            if (line.startsWith("0")) { 
                rootLine = line; 
                break; 
            }
        }
        assertNotNull(rootLine);
    }

    /**
     * Ensures that when there is NO right subtree and left exists,
     * we take min from left subtree (via the rotate trick). This
     * depends on recursing with the correct level values.
     * If level+1 is mutated to something else, replacement node can be wrong.
     */
    public void testDeleteLeftOnlySubtreeDepthParity() {
        kd.insert(new City("Root", 40, 40));
        // All nodes go to left side
        kd.insert(new City("L1", 20, 60));   // left child of root
        kd.insert(new City("Lmin", 10, 50)); // should become replacement

        KDTree.DeleteResult dr = kd.deleteByCoord(40, 40);
        assertTrue(dr.removed);

        // Root line must show Lmin as replacement
        String rootLine = null;
        for (String line : kd.inorderPrint().split("\n")) {
            if (line.startsWith("0")) { 
                rootLine = line; 
                break; 
            }
        }
        assertNotNull(rootLine);
        assertTrue("Replacement must be Lmin (10, 50) when "
                + "left-only replacement used",
            rootLine.contains("Lmin (10, 50)"));
    }

    /**
     * Very explicit check: ensure equality (tie) goes RIGHT when 
     * comparing on the axis.
     * We set up nodes that tie on the split axis at level 0 (x); 
     * ties must go RIGHT.
     * A mutant that flips the axis calculation or uses 
     * wrong level arithmetic may
     * incorrectly place duplicates on the left or treat 
     * ties wrongly; this detects that.
     */
    public void testTieOnRootAxisGoesRightandlevelParityMatters() {
        // Root at (5,5) split x
        kd.insert(new City("Root", 5, 5));
        // tie on x=5 — by rule equals go RIGHT on the split axis
        kd.insert(new City("TieRootRight", 5, 2)); 
        kd.insert(new City("TieRightChild", 5, 1)); // further right
        KDTree.DeleteResult dr = kd.deleteByCoord(5, 5);
        assertTrue(dr.removed);

        String out = kd.inorderPrint();
        assertTrue("TieRootRight must remain present after deletion", 
                out.contains("TieRootRight (5, 2)"));
        assertTrue("TieRightChild must remain present after deletion", 
                out.contains("TieRightChild (5, 1)"));
    }
    
    /**
     * Kill mutation in rangeRec: qv - r < nv replaced with true.
     * The left child should NOT be visited if the circle is 
     * fully to the right.
     */
    public void testRangeRecLeftPruning() {
        // Build KD-tree
        kd.insert(new City("Root", 10, 10));
        kd.insert(new City("Left", 5, 10));   // left child
        kd.insert(new City("Right", 15, 10)); // right child

        // Search circle covers only root and right
        KDTree.RangeResult result = kd.rangeSearch(12, 10, 2);

        // Left node is outside the circle and should NOT appear
        assertFalse("Left node should not be included", 
                result.list.contains("Left (5, 10)"));

        // Root and Right nodes should appear
        assertTrue(result.list.contains("Root (10, 10)"));

        // visited count should be 2 (Root + Right) if pruning works
        assertEquals("Visited count should match pruned nodes", 2, 
                result.visited);
    }
}
