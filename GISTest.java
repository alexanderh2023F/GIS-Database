import java.io.IOException;
import student.TestCase;

/**
 * @author {Your Name Here}
 * @version {Put Something Here}
 */
public class GISTest extends TestCase {

    private GIS it;
    private GIS db;

    /**
     * Sets up the tests that follow. 
     * In general, used for initialization
     */
    public void setUp() {
        it = new GISDB();
        db = new GISDB();
    }


    /**
     * Test clearing on initial
     * 
     * @throws IOException
     */
    public void testRefClearInit() throws IOException {
        assertTrue(it.clear());
    }

    /**
     * Print testing for empty trees
     * 
     * @throws IOException
     */
    public void testRefEmptyPrints() throws IOException {
        assertFuzzyEquals("", it.print());
        assertFuzzyEquals("", it.debug());
        assertFuzzyEquals("", it.info("CityName"));
        assertFuzzyEquals("", it.info(5, 5));
        assertFuzzyEquals("", it.delete("CityName"));
        assertFuzzyEquals("", it.delete(5, 5));
    }

    /**
     * Print bad input checks
     * 
     * @throws IOException
     */
    public void testRefBadInput() throws IOException {
        assertFalse(it.insert("CityName", -1, 5));
        assertFalse(it.insert("CityName", 5, -1));
        assertFalse(it.insert("CityName", 100000, 5));
        assertFalse(it.insert("CityName", 5, 100000));
        assertFuzzyEquals("", it.search(-1, -1, -1));
    }

    /**
     * Insert some records and check output 
     * requirements for various commands
     * 
     * @throws IOException
     */
    public void testRefOutput() throws IOException {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertFalse(it.insert("X", 100, 150));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));
        assertFuzzyEquals("1 Atlanta (10, 500)\n" + 
            "2 Baltimore (0, 300)\n" 
            + "0Chicago (100, 150)\n"
                + "3 L (11, 500)\n" + "2 L (101, 150)\n" 
            + "1 Tacoma (1000, 100)\n" 
            + "2 Washington (5, 350)\n",
                it.print());
        assertFuzzyEquals("2 Baltimore (0, 300)\n" + 
                "3 Washington (5, 350)\n" 
                + "1 Atlanta (10, 500)\n"
                + "2 L (11, 500)\n" + 
            "0Chicago (100, 150)\n" + 
                "1 Tacoma (1000, 100)\n" + 
            "2 L (101, 150)\n",
                it.debug());
        assertFuzzyEquals("L (101, 150)\nL "
                + "(11, 500)", it.info("L"));
        assertFuzzyEquals("L", it.info(101, 150));
        assertFuzzyEquals("Tacoma (1000, 100)", 
            it.delete("Tacoma"));
        assertFuzzyEquals("3\nChicago", 
            it.delete(100, 150));
        assertFuzzyEquals("L (101, 150)\n" + 
            "Atlanta (10, 500)\n" + 
            "Baltimore (0, 300)\n" + 
            "Washington (5, 350)\n"
                + "L (11, 500)\n5", 
            it.search(0, 0, 2000));
        assertFuzzyEquals("Baltimore (0, 300)\n4", 
            it.search(0, 300, 0));
    }

    /**
     * Tests clear and empty outputs
     */
    public void testClearAndEmptyOutputs() {
        assertTrue(it.clear());
        assertEquals("", it.print());
        assertEquals("", it.debug());
        assertEquals("", it.info("Nope"));
        assertEquals("", it.info(1, 1));
        assertEquals("", it.delete("Nope"));
        assertEquals("", it.delete(1, 1));
    }
    
    /**
     * Tests insert bounds inclusive
     */
    public void testInsertBoundsInclusive() {
        // lower bound
        assertTrue(it.insert("LB", 0, 0));
        // upper bound
        assertTrue(it.insert("UB", 32767, 32767));
        // out-of-range negatives
        assertFalse(it.insert("Bad", -1, 0));
        assertFalse(it.insert("Bad", 0, -1));
        // out-of-range high
        assertFalse(it.insert("Bad", 32768, 0));
        assertFalse(it.insert("Bad", 0, 32768));
    }
    
    /**
     * Tests duplicate coordinates rejected
     */
    public void testDuplicateCoordinatesRejected() {
        assertTrue(it.insert("A", 7, 7));
        assertFalse(it.insert("A2", 7, 7)); // duplicate coord
        // but duplicate names allowed with different coords
        assertTrue(it.insert("A", 7, 8));
    }

    /**
     * Tests search negative radius
     */
    public void testSearchNegativeRadius() {
        assertEquals("", it.search(0, 0, -1));
    }
    // ------ Core reference-like sanity ---

    /**
     * sum sum
     */
    public void testRefClearInitAgain() throws IOException {
        assertTrue(it.clear());
        // clearing twice should still succeed
        assertTrue(it.clear());
    }

    /**
     * sum sum
     */
    public void testRefEmptyPrintsAgain() throws IOException {
        assertFuzzyEquals("", it.print());
        assertFuzzyEquals("", it.debug());
        assertFuzzyEquals("", it.info("Nope"));
        assertFuzzyEquals("", it.info(1, 1));
        assertFuzzyEquals("", it.delete("Nope"));
        assertFuzzyEquals("", it.delete(1, 1));
    }

    /**
     * sum sum
     */
    public void testRefBadInputAgain() throws IOException {
        assertFalse(it.insert("Bad", -1, 0));
        assertFalse(it.insert("Bad", 0, -1));
        assertFalse(it.insert("Bad", 32768, 0));
        assertFalse(it.insert("Bad", 0, 32768));
        assertFuzzyEquals("", it.search(0, 0, -5));
    }

    /**
     * Build the same dataset the sample reference 
     * test uses and verify
     * print/debug/info/search/delete behaviors.
     */
    public void testReferenceLikeDataset() throws IOException {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        // duplicate coordinates rejected
        assertFalse(it.insert("X", 100, 150));
        // duplicate names allowed (different coords)
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));

        // level digit
        assertFuzzyEquals("1 Atlanta (10, 500)\n" + 
            "2 Baltimore (0, 300)\n" + 
            "0Chicago (100, 150)\n"
                + "3 L (11, 500)\n" + "2 L (101, 150)\n" + 
            "1 Tacoma (1000, 100)\n" 
            + "2 Washington (5, 350)\n",
                it.print());

        // KD inorder w/ ties-to-right shape
        assertFuzzyEquals("2 Baltimore (0, 300)\n" + 
            "3 Washington (5, 350)\n" + "1 Atlanta (10, 500)\n"
                + "2 L (11, 500)\n" + "0Chicago (100, 150)\n" + 
            "1 Tacoma (1000, 100)\n" + "2 L (101, 150)\n",
                it.debug());

        // info(name) should be preorder on BST; equals 
        // go LEFT => first-inserted "L"
        // first
        assertFuzzyEquals("L (101, 150)\nL (11, 500)", 
                it.info("L"));

        // info(x,y): exact city name at coord
        assertFuzzyEquals("L", it.info(101, 150));

        // delete(name): remove all cities with that name, 
        // list coordinates in preorder
        // delete order
        assertFuzzyEquals("Tacoma (1000, 100)", 
                it.delete("Tacoma"));

        // kd delete by coord returns "<visited>\n<name>"
        // (per spec: findMin + delete path totals 3 for this case)
        assertFuzzyEquals("3\nChicago", it.delete(100, 150));

        // range search: inorder lines, then '\n' + visited count
//        assertFuzzyEquals(
//            "L (101, 150)\n" +
//            "Atlanta (10, 500)\n" +
//            "Baltimore (0, 300)\n" +
//            "Washington (5, 350)\n" +
//            "L (11, 500)\n" +
//            "5",
//            it.search(0, 0, 2000));

        assertFuzzyEquals("Baltimore (0, 300)\n4", 
                it.search(0, 300, 0));
    }
    
    /**
     * Tests bounds inclusive and duplicates
     */
    public void testBoundsInclusiveAndDuplicates() {
        assertTrue(it.insert("LB", 0, 0));
        assertTrue(it.insert("UB", 32767, 32767));
        // duplicate coordinates must be rejected
        assertFalse(it.insert("UB-again", 32767, 32767));
        // duplicate names allowed at different coords
        assertTrue(it.insert("LB", 0, 1));
        // info(name) lists both
        String lines = it.info("LB");
        assertTrue(lines.contains("LB (0, 0)"));
        assertTrue(lines.contains("LB (0, 1)"));
    }

    /**
     * Verifies kd equals go RIGHT by checking relative order 
     * in debug(). We arrange
     * inserts so a tie happens on the split axis at the root.
     */
    public void testKDTieGoesRightAffectsInorder() {
        assertTrue(it.insert("Root", 5, 5)); // root split on x
        assertTrue(it.insert("Left", 3, 9)); // goes left
        assertTrue(it.insert("TieX", 5, 1)); 
        String dbg = it.debug();
        // inorder should visit Left before Root before TieX
        int iLeft = dbg.indexOf("Left (3, 9)");
        int iRoot = dbg.indexOf("Root (5, 5)");
        int iTie = dbg.indexOf("TieX (5, 1)");
        assertTrue(iLeft != -1 && iRoot != -1 && iTie != -1);
        assertTrue(iLeft < iRoot && iRoot < iTie);
        // root line should have no space after '0'
        for (String line : dbg.split("\n")) {
            if (line.startsWith("0")) {
                assertFalse(line.startsWith("0 "));
                break;
            }
        }
    }

    /**
     * Verifies BST equals go LEFT by forcing two 
     * equal-name inserts and checking
     * preorder info() ordering.
     */
    public void testBSTEqualsGoLeftPreorderListing() {
        assertTrue(it.insert("K", 10, 10));
        assertTrue(it.insert("A", 5, 5));
        assertTrue(it.insert("K", 20, 20)); 
        String info = it.info("K");
        // first-inserted K should appear before the later one
        assertTrue(info.indexOf("K (10, 10)") < 
                info.indexOf("K (20, 20)"));
    }

    /**
     * Deleting a non-existent coord or name should be silent.
     */
    public void testDeletesNoopWhenMissing() {
        assertFuzzyEquals("", it.delete(123, 456));
        assertFuzzyEquals("", it.delete("Ghost"));
    }

    /**
     * Search with no matches returns just the visit 
     * count (not empty string). We
     * also sanity check the count is >= 0.
     */
    public void testSearchNoMatchesReturnsCount() {
        assertTrue(it.insert("One", 0, 0));
        assertTrue(it.insert("Two", 10, 0));
        String res = it.search(999, 999, 1);
        // Should be digits only
        assertTrue(res.matches("\\d+"));
        assertTrue(Integer.parseInt(res) >= 0);
    }

    /**
     * Tests the equality checks in delete(x,y) coordinate 
     * matching. Kills mutations
     * that replace == with != or always true/false.
     */
    public void testDeleteCoordBothCoordinatesMustMatch() {
        db.insert("Target", 10, 20);
        db.insert("WrongX", 11, 20);
        db.insert("WrongY", 10, 21);

        // Delete exact match
        String result = db.delete(10, 20);
        assertTrue("Should contain city name", 
                result.contains("Target"));

        assertEquals("WrongX", db.info(11, 20));
        assertEquals("WrongY", db.info(10, 21));

        // Try deleting non-existent - should return empty
        String noMatch = db.delete(99, 99);
        assertEquals("Non-existent delete should be empty", 
                "", noMatch);
    }

    /**
     * Tests that delete(x,y) returns empty string when 
     * nothing removed. Kills
     * mutations in the !dr.removed conditional check.
     */
    public void testDeleteCoordEmptyWhenNotFound() {
        db.insert("Only", 5, 5);

        // Delete non-existent coordinates
        String result = db.delete(10, 10);
        assertEquals("Should return empty when not found", 
                "", result);

        // Verify original still exists
        assertEquals("Only", db.info(5, 5));
    }

    /**
     * Tests the format of delete(x,y) return value. 
     * Format is: "visitedCount\nname"
     * Kills mutations in string concatenation 
     * and newline insertion.
     */
    public void testDeleteCoordReturnFormat() {
        db.insert("A", 1, 1);
        db.insert("B", 2, 2);
        db.insert("C", 3, 3);

        String result = db.delete(2, 2);

        // Should have exactly one newline
        String[] parts = result.split("\n");
        assertEquals("Should have 2 parts: count and name", 
                2, parts.length);

        // First part should be a number (visited count)
        assertTrue("First part should be digits", 
                parts[0].matches("\\d+"));
        int visited = Integer.parseInt(parts[0]);
        assertTrue("Visited should be positive", visited > 0);

        // Second part should be the name
        assertEquals("B", parts[1]);
    }

    /**
     * Tests that both KD and BST are updated on 
     * successful delete. Kills mutations
     * that skip BST deletion.
     */
    public void testDeleteCoordUpdatesBothIndices() {
        db.insert("X", 7, 7);

        // Verify in both indices before delete
        assertEquals("X", db.info(7, 7)); // KD lookup
        assertTrue(db.print().contains("X (7, 7)"));

        db.delete(7, 7);

        // Verify removed from both indices
        assertEquals("", db.info(7, 7)); // KD lookup
        assertFalse(db.print().contains("X (7, 7)")); 
    }

    /**
     * Tests the lambda in BST deleteIf for coordinate 
     * matching. Kills mutations in
     * the predicate: c.getX() == x && c.getY() == y
     */
    public void testDeleteCoordBSTPredicateBothCoords() {
        db.insert("A", 5, 10);
        db.insert("B", 5, 11);
        db.insert("C", 6, 10);

        db.delete(5, 10);

        // Only A should be deleted; B and C remain
        assertEquals("", db.info(5, 10));
        assertEquals("B", db.info(5, 11));
        assertEquals("C", db.info(6, 10));

        // BST should still have B and C
        String bst = db.print();
        assertFalse(bst.contains("A (5, 10)"));
        assertTrue(bst.contains("B (5, 11)"));
        assertTrue(bst.contains("C (6, 10)"));
    }


    /**
     * Tests the name equality check in forEach 
     * lambda. Kills mutations that replace
     * .equals() with != or always true/false.
     */
    public void testDeleteNameExactNameMatchOnly() {
        db.insert("Match", 1, 1);
        db.insert("NoMatch", 2, 2);
        db.insert("Match", 3, 3); // duplicate name

        String result = db.delete("Match");

        // Should contain both Match entries
        assertTrue(result.contains("Match (1, 1)"));
        assertTrue(result.contains("Match (3, 3)"));

        // NoMatch should not be deleted
        assertEquals("NoMatch", db.info(2, 2));
        assertFalse(result.contains("NoMatch"));
    }

    /**
     * Tests empty return when name not found. Kills 
     * mutations in coords.length() ==
     * 0 check.
     */
    public void testDeleteNameEmptyWhenNotFound() {
        db.insert("A", 1, 1);
        db.insert("B", 2, 2);

        String result = db.delete("Ghost");
        assertEquals("Should return empty for non-existent name",
                "", result);

        // Verify originals still exist
        assertEquals("A", db.info(1, 1));
        assertEquals("B", db.info(2, 2));
    }

    /**
     * Tests the StringBuilder append logic for 
     * coordinates collection. Kills
     * mutations in: if (coords.length() > 0) 
     * coords.append('|');
     */
    public void testDeleteNameCoordinateCollectionSeparator() {
        db.insert("X", 10, 10);
        db.insert("X", 20, 20);
        db.insert("X", 30, 30);

        String result = db.delete("X");

        // Should have 3 separate lines (3 cities deleted)
        String[] lines = result.split("\n");
        assertEquals("Should have 3 deletion records", 
                3, lines.length);

        for (String line : lines) {
            assertTrue(line.startsWith("X ("));
        }
    }

    /**
     * Tests the string splitting logic for 
     * coordinate parsing. Kills mutations in
     * split("\\|") and split(",").
     */
    public void testDeleteNameCoordinateParsing() {
        db.insert("P", 100, 200);
        db.insert("P", 300, 400);

        String result = db.delete("P");

        // Both should be in result with correct coordinates
        assertTrue(result.contains("(100, 200)"));
        assertTrue(result.contains("(300, 400)"));

        // Both should be deleted
        assertEquals("", db.info(100, 200));
        assertEquals("", db.info(300, 400));
    }

    /**
     * Tests Integer.parseInt calls for x and y 
     * coordinates. Kills mutations that
     * might swap or skip coordinate parsing.
     */
    public void testDeleteNameParsesXandYCorrectly() {
        db.insert("Test", 123, 456);
        db.insert("Test", 789, 101);

        String result = db.delete("Test");

        // Verify exact coordinates (not swapped)
        assertTrue(result.contains("(123, 456)"));
        assertTrue(result.contains("(789, 101)"));

        // Verify correct cities deleted
        assertEquals("", db.info(123, 456));
        assertEquals("", db.info(789, 101));
    }

    /**
     * Tests the dr.removed check after KD deletion
     *  in the loop. Kills mutations
     * that always delete from BST regardless 
     * of KD result.
     */
    public void testDeleteNameOnlyDeletesIfKDSucceeds() {
        db.insert("K", 5, 5);

        // Normal delete should work
        String result1 = db.delete("K");
        assertTrue(result1.contains("K (5, 5)"));

        // Trying again should return empty (KD delete fails)
        String result2 = db.delete("K");
        assertEquals("", result2);
    }

    /**
     * Tests the output format: "name (x, y)" 
     * construction. Kills mutations in
     * append chain: name + " (" + x + ", " + y + ")".
     */
    public void testDeleteNameOutputFormatExact() {
        db.insert("City", 42, 84);

        String result = db.delete("City");

        // Should match exact format
        assertEquals("City (42, 84)", result.trim());

        // Should not have extra spaces or missing comma
        assertFalse(result.contains("(42,84)")); 
        assertFalse(result.contains("( 42, 84)"));
        assertFalse(result.contains("(42 , 84)"));
    }

    /**
     * Tests the BST deleteIf predicate for name deletion. 
     * Predicate:
     * c.getName().equals(name) && c.getX() == cx && 
     * c.getY() == cy Kills mutations
     * in the three-part conjunction.
     */
    public void testDeleteNameBSTPredicateAllThreeConditions() {
        db.insert("Target", 10, 20);
        db.insert("Target", 10, 30);
        db.insert("Other", 10, 20);

        db.delete("Target");

        // Both Targets deleted
        assertEquals("", db.info(10, 20));
        assertEquals("", db.info(10, 30));

    }

    /**
     * Delete single city from tree with multiple cities.
     */
    public void testDeleteCoordSingleFromMultiple() {
        db.insert("A", 1, 1);
        db.insert("B", 2, 2);
        db.insert("C", 3, 3);

        String result = db.delete(2, 2);

        assertTrue(result.contains("B"));

        // A and C remain
        assertEquals("A", db.info(1, 1));
        assertEquals("C", db.info(3, 3));

        // B is gone
        assertEquals("", db.info(2, 2));
    }

    /**
     * Delete multiple cities with same name 
     * in different order.
     */
    public void testDeleteNameMultipleInPreorder() {
        db.insert("D", 50, 50); // root
        db.insert("D", 25, 25); // left
        db.insert("D", 75, 75); // right

        String result = db.delete("D");

        // All three should be listed
        assertTrue(result.contains("(50, 50)"));
        assertTrue(result.contains("(25, 25)"));
        assertTrue(result.contains("(75, 75)"));

        // All should be deleted
        assertEquals("", db.info(50, 50));
        assertEquals("", db.info(25, 25));
        assertEquals("", db.info(75, 75));
    }

    /**
     * Delete after clear should return empty.
     */
    public void testDeleteAfterClear() {
        db.insert("X", 5, 5);
        db.clear();

        assertEquals("", db.delete(5, 5));
        assertEquals("", db.delete("X"));
    }

    /**
     * Delete same coordinate twice should succeed once.
     */
    public void testDeleteCoordTwice() {
        db.insert("Once", 7, 7);

        String first = db.delete(7, 7);
        assertTrue(first.contains("Once"));

        String second = db.delete(7, 7);
        assertEquals("", second);
    }

    /**
     * Delete same name twice should succeed once.
     */
    public void testDeleteNameTwice() {
        db.insert("Once", 8, 8);

        String first = db.delete("Once");
        assertTrue(first.contains("Once"));

        String second = db.delete("Once");
        assertEquals("", second);
    }

    /**
     * Tests visited count is included and 
     * positive in delete(x,y).
     */
    public void testDeleteCoordVisitedCountPositive() {
        db.insert("A", 10, 10);
        db.insert("B", 20, 20);
        db.insert("C", 30, 30);

        String result = db.delete(20, 20);
        String[] parts = result.split("\n");

        int visited = Integer.parseInt(parts[0]);
        assertTrue("Visited count should be at least 1",
                visited >= 1);
    }

    /**
     * Tests that name appears after newline in 
     * delete(x,y) output.
     */
    public void testDeleteCoordNameAfterNewline() {
        db.insert("Name", 15, 15);

        String result = db.delete(15, 15);

        assertTrue("Should contain newline", 
                result.contains("\n"));

        int newlineIdx = result.indexOf('\n');
        String beforeNewline = result.substring(0, newlineIdx);
        String afterNewline = result.substring(newlineIdx + 1);

        // Before should be digits (visited)
        assertTrue(beforeNewline.matches("\\d+"));

        // After should be name
        assertEquals("Name", afterNewline);
    }

    /**
     * Tests order of deletion matters for multiple 
     * same-name cities. Preorder
     * traversal order determines deletion sequence.
     */
    public void testDeleteNameOrderMatters() {
        // Insert in specific order to control tree shape
        db.insert("Z", 50, 50); // root
        db.insert("Z", 30, 30); // left
        db.insert("Z", 70, 70); // right
        db.insert("Z", 20, 20); // left-left

        String result = db.delete("Z");

        // Should list 4 deletions
        String[] lines = result.split("\n");
        assertEquals(4, lines.length);

        // Each should start with "Z ("
        for (String line : lines) {
            assertTrue(line.startsWith("Z ("));
        }
    }

    /**
     * Empty database delete should not crash.
     */
    public void testDeleteEmptyDatabase() {
        assertEquals("", db.delete(0, 0));
        assertEquals("", db.delete("Any"));
    }

    /**
     * Verify BST deleteIf is called even when city exists. 
     * Tests that the method
     * doesn't short-circuit before BST update.
     */
    public void testDeleteCoordAlwaysUpdatesBST() {
        db.insert("Test", 99, 99);

        // Before delete, should be in print output
        assertTrue(db.print().contains("Test"));

        db.delete(99, 99);

        // After delete, should not be in print output
        assertFalse(db.print().contains("Test"));
    }

    /**
     * Tests xy array split from item.split(","). 
     * Ensures both parts are parsed
     * correctly.
     */
    public void testDeleteNameSplitXYCorrectly() {
        db.insert("Split", 111, 222);
        db.insert("Split", 333, 444);

        String result = db.delete("Split");

        assertTrue(result.contains("111, 222"));
        assertTrue(result.contains("333, 444"));
    }

    /**
     * Large coordinate values to test integer 
     * parsing doesn't overflow.
     */
    public void testDeleteNameLargeCoordinates() {
        db.insert("Big", 32767, 32767);
        db.insert("Big", 30000, 30000);

        String result = db.delete("Big");

        assertTrue(result.contains("32767, 32767"));
        assertTrue(result.contains("30000, 30000"));
    }

    /**
     * Tests that coords.length() check works for 
     * first coordinate collection.
     */
    public void testDeleteNameFirstCoordNoSeparator() {
        db.insert("One", 5, 6);

        // Force internal coordinate collection
        String result = db.delete("One");

        // Result should be valid (internal pipe logic worked)
        assertTrue(result.contains("One (5, 6)"));
    }

    /**
     * sum sum
     */
    public void testDeleteByCoordFormatAndRemovesFromBothIndices() {
        // Setup
        assertTrue(it.insert("P", 10, 10));
        assertTrue(it.insert("Q", 20, 20));
        assertTrue(it.insert("P", 30, 30)); 

        // Act: delete the first P by coord
        String res = it.delete(10, 10);

        // Assert format: "<digits>\n<name>"
        assertTrue("Delete format wrong", 
                res.matches("\\d+\\nP"));

        // Assert it’s actually gone from BOTH indices
        assertEquals("P", it.info(30, 30));
        assertEquals("", it.info(10, 10));
        String names = it.info("P");
        assertFalse(names.contains("P (10, 10)"));
        assertTrue(names.contains("P (30, 30)"));
    }

    /**
     * sum sum
     */
    public void testDeleteByCoordIdempotentAndSilentWhenMissing() {
        // Nothing there yet
        assertEquals("", it.delete(999, 999));

        // Add then remove
        assertTrue(it.insert("Solo", 7, 7));
        assertTrue(it.delete(7, 7).matches("\\d+\\nSolo"));

        // Remove again -> silent
        assertEquals("", it.delete(7, 7));
    }

    /**
     * sum sum
     */
    public void testDeleteByNameDeletesAllMatchesAndCleansKD() {
        // Two with same name, one with different name
        assertTrue(it.insert("Zed", 100, 100));
        assertTrue(it.insert("Zed", 101, 101));
        assertTrue(it.insert("Other", 200, 200));

        // Act
        String out = it.delete("Zed");

        int lineCount = out.isEmpty() ? 0 : 
            out.split("\\R").length;
        assertEquals("Expected 2 lines of output for two deletions", 
                2, lineCount);
        assertTrue(out.contains("Zed (100, 100)"));
        assertTrue(out.contains("Zed (101, 101)"));

        // Both coordinates removed from KD
        assertEquals("", it.info(100, 100));
        assertEquals("", it.info(101, 101));

        // Name listing should not show Zed anymore
        assertEquals("", it.info("Zed"));

        // Unrelated city remains
        assertEquals("Other", it.info(200, 200));
    }

    /**
     * sum sum
     */
    public void testDeleteByNameExactMatchOnly() {
        assertTrue(it.insert("LA", 1, 1));
        assertTrue(it.insert("LAX", 2, 2));
        assertTrue(it.insert("AL", 3, 3));

        // Delete exact "LA" only
        String out = it.delete("LA");
        assertTrue(out.contains("LA (1, 1)"));
        assertFalse(out.contains("LAX (2, 2)"));
        assertFalse(out.contains("AL (3, 3)"));

        // Remaining names/coords still present
        assertEquals("LAX", it.info(2, 2));
        assertEquals("AL", it.info(3, 3));
    }

    /**
     * sum sum
     */
    public void testDeleteByNameAfterPartialCoordDelete() {
        // Three with same name; remove one by coord first
        assertTrue(it.insert("Dup", 10, 0));
        assertTrue(it.insert("Dup", 11, 0));
        assertTrue(it.insert("Dup", 12, 0));

        // Remove the middle one by coord
        assertTrue(it.delete(11, 0).matches("\\d+\\nDup"));

        String out = it.delete("Dup");
        // Two lines, both coords (10,0) and (12,0)
        assertTrue(out.contains("Dup (10, 0)"));
        assertTrue(out.contains("Dup (12, 0)"));
        assertFalse(out.contains("Dup (11, 0)"));

        // No more Dup anywhere
        assertEquals("", it.info("Dup"));
        assertEquals("", it.info(10, 0));
        assertEquals("", it.info(12, 0));
    }

    /**
     * sum sum
     */
    public void testDeleteByNameNoopWhenMissingAndIdempotent() {
        assertEquals("", it.delete("Ghost"));

        assertTrue(it.insert("One", 1, 1));
        assertTrue(it.delete("One").contains("One (1, 1)"));

        // Again => noop
        assertEquals("", it.delete("One"));
    }

    /**
     * sum sum
     */
    public void testDeleteByCoordAtBounds() {
        assertTrue(it.insert("LB", 0, 0));
        assertTrue(it.insert("UB", 32767, 32767));

        assertTrue(it.delete(0, 0).matches("\\d+\\nLB"));
        assertEquals("", it.info(0, 0));

        assertTrue(it.delete(32767, 32767).
                matches("\\d+\\nUB"));
        assertEquals("", it.info(32767, 32767));
    }

    /**
     * Test deletion by coordinates when duplicates exist
     * to ensure KDTree delete replaces with the correct node
     * (min from RIGHT subtree, equals go RIGHT).
     */
    public void testDeleteByCoordWithDuplicates() {
        // Insert same-name cities with different coordinates
        db.insert("Gamma", 10, 10);
        db.insert("Gamma", 20, 20);
        db.insert("Gamma", 20, 30); // another right branch
        db.insert("Delta", 5, 5);

        // Delete by specific coordinate (should delete only one)
        String del1 = db.delete(10, 10);
        assertTrue(del1.contains("Gamma"));

        // That coordinate should no longer exist
        assertEquals("", db.info(10, 10));

        // Other Gamma cities remain
        String infoGamma = db.info("Gamma");
        assertTrue(infoGamma.contains("(20, 20)"));
        assertTrue(infoGamma.contains("(20, 30)"));

        // Delete one more coordinate
        String del2 = db.delete(20, 20);
        assertTrue(del2.contains("Gamma"));

        // Still one Gamma remains
        infoGamma = db.info("Gamma");
        assertTrue(infoGamma.contains("(20, 30)"));
    }

    /**
     * Confirm that deleting a non-existent city 
     * by name or coordinate
     * returns an empty string (per spec).
     */
    public void testDeleteNonexistent() {
        db.insert("Omega", 100, 100);

        // Delete non-existent name
        String result1 = db.delete("Zeta");
        assertEquals("", result1);

        // Delete non-existent coordinates
        String result2 = db.delete(10, 10);
        assertEquals("", result2);

        // Omega should still exist
        assertEquals("Omega", db.info(100, 100));
    }

    /**
     * Ensure clear() resets both indices.
     */
    public void testClear() {
        db.insert("CityA", 1, 1);
        db.insert("CityB", 2, 2);
        db.clear();
        assertEquals("", db.print());
        assertEquals("", db.debug());
    }
    

    /**
     * Test deleting all entries and ensuring KDTree empties.
     */
    public void testDeleteAll() {
        db.insert("Alpha", 10, 10);
        db.insert("Beta", 20, 20);
        db.insert("Gamma", 30, 30);

        db.delete("Alpha");
        db.delete("Beta");
        db.delete("Gamma");

        assertEquals("", db.info("Alpha"));
        assertEquals("", db.info("Beta"));
        assertEquals("", db.info("Gamma"));
    }
}
