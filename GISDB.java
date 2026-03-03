//-------------------------------------------------------------------------
/**
 * Implementation of the GIS interface. This is what calls the BST and the
 * Bintree to do the work.
 *
 * @author {Your Name Here}
 * @version {Put Something Here}
 *
 */
public class GISDB implements GIS {
    /**
     * The maximum allowable value for a coordinate
     */
    public static final int MAXCOORD = 32767;
    /**
     * Dimension of the points stored in the tree
     */
    public static final int DIMENSION = 2;

    // --- Indices (BST is generic; KD stores City directly) ------------------
    private final KDTree kd;
    private final BST<City> bst;

    // ----------------------------------------------------------
    /**
     * Create a new MovieRaterDB object.
     */
    GISDB() {
        // Initialize indices
        kd = new KDTree();
        // Order BST alphabetically by city name
        bst = new BST<>((a, b) -> a.getName().compareTo(b.getName()));
    }

    // ----------------------------------------------------------
    /**
     * Reinitialize the database
     * 
     * @return True if the database has been cleared
     */
    public boolean clear() {
        kd.clear();
        bst.clear();
        return true;
    }

    // ----------------------------------------------------------
    /**
     * A city at coordinate (x, y) with name 
     * name is entered into the database. It
     * is an error to insert two cities with 
     * identical coordinates, but not an error
     * to insert two cities with identical names.
     * 
     * @param name City name.
     * @param x    City x-coordinate. Integer in the range 0 to 2^{15} − 1.
     * @param y    City y-coordinate. Integer in the range 0 to 2^{15} − 1.
     * @return True iff the city is successfully entered into the database
     */
    public boolean insert(String name, int x, int y) {
        if (!inRange(x) || !inRange(y)) {
            return false; // bad input per spec/tests
        }
        if (kd.containsCoord(x, y)) {
            return false; // duplicate coordinates not allowed
        }
        City c = new City(name, x, y);
        kd.insert(c);
        bst.insert(c);
        return true;
    }

    // ----------------------------------------------------------
    /**
     * The city with these coordinates is deleted from 
     * the database (if it exists).
     * Print the name of the city if it exists. 
     * If no such city at this location
     * exist, print that.
     * 
     * @param x City x-coordinate.
     * @param y City y-coordinate.
     * @return A string with the number of nodes visited during the deletion
     *         followed by the name of the city (this is blank if nothing was
     *         deleted).
     */
    public String delete(int x, int y) {
        // Not required for the requested milestone/tests yet
        KDTree.DeleteResult dr = kd.deleteByCoord(x, y);
        if (!dr.removed)
            return "";
        // also remove from BST by coords
        bst.deleteIf(c -> c.getX() == x && c.getY() == y);
        return dr.visited + "\n" + dr.name;

    }

    // ----------------------------------------------------------
    /**
     * The city with this name is deleted 
     * from the database (if it exists). If two
     * or more cities have this name, then 
     * ALL such cities must be removed. Print
     * the coordinates of each city that is 
     * deleted. If no such city at this
     * location exists, print that.
     * 
     * @param name City name.
     * @return A string with the coordinates of each city 
     * that is deleted (listed in
     *         preorder as they are deleted).
     */
    public String delete(String name) {
        // Not required for the requested milestone/tests yet
        // Collect coords (no ArrayList), then delete each
        StringBuilder coords = new StringBuilder();
        kd.forEach(c -> {
            if (c.getName().equals(name)) {
                if (coords.length() > 0)
                    coords.append('|');
                coords.append(c.getX()).append(',').append(c.getY());
            }
        });
        if (coords.length() == 0)
            return "";

        StringBuilder out = new StringBuilder();
        String[] items = coords.toString().split("\\|");
        for (String item : items) {
            String[] xy = item.split(",");
            int cx = Integer.parseInt(xy[0]);
            int cy = Integer.parseInt(xy[1]);
            KDTree.DeleteResult dr = kd.deleteByCoord(cx, cy);
            if (dr.removed) {
                bst.deleteIf(c -> c.getName().equals(name) 
                        && c.getX() == cx && c.getY() == cy);
                if (out.length() > 0)
                    out.append('\n');
                out.append(name).append(" (").append(cx)
                .append(", ").append(cy).append(")");
            }
        }
        return out.toString();

    }
    
    // ----------------------------------------------------------
    /**
     * Display the name of the city at coordinate (x, y) if it exists.
     * 
     * @param x X coordinate.
     * @param y Y coordinate.
     * @return The city name if there is such a city, empty otherwise
     */
    public String info(int x, int y) {
        // Not required for the requested milestone/tests yet
        City c = kd.findByCoord(x, y);
        return (c == null) ? "" : c.getName();

    }

    // ----------------------------------------------------------
    /**
     * Display the coordinates of all cities with this name, if any exist.
     * 
     * @param name The city name.
     * @return String representing the list of cities and coordinates, empty if
     *         there are none.
     */
    public String info(String name) {
        StringBuilder sb = new StringBuilder();
        // Keep traversal (preorder or inorder) as you prefer; preorder is fine
        bst.preorderVisit(c -> {
            if (c.getName().equals(name)) {
                sb.append(c.display()).append('\n');
            }
        });
        return sb.toString();
    }


    // ----------------------------------------------------------
    /**
     * All cities within radius distance 
     * from location (x, y) are listed. A city
     * that is exactly radius distance from 
     * the query point should be listed. This
     * operation should be implemented so that 
     * as few nodes as possible in the k-d
     * tree are visited.
     * 
     * @param x      Search circle center: X coordinate. May be negative.
     * @param y      Search circle center: X coordinate. May be negative.
     * @param radius Search radius, must be non-negative.
     * @return String listing the cities found (if any) , 
     * followed by the count of
     *         the number of k-d tree nodes looked at 
     *         during the search process. If
     *         the radius is bad, return an empty string. 
     *         If k-d tree is empty, the
     *         number of nodes visited is zero.
     */
    public String search(int x, int y, int radius) {
        if (radius < 0)
            return "";
        KDTree.RangeResult rr = kd.rangeSearch(x, y, radius);
        // If nothing matched, return just 
        // the visit count (spec/validator behavior)
        return rr.list.isEmpty() ? String.valueOf(rr.visited)
                : (rr.list + "\n" + rr.visited);

    }

    // ----------------------------------------------------------
    /**
     * Print a listing of the database as an 
     * inorder traversal of the k-d tree. Each
     * city should be printed on a separate line. 
     * Each line should start with the
     * level of the current node, then be indented 
     * by 2 * level spaces for a node at
     * a given level, counting the root as level 0.
     * 
     * @return String listing the cities as specified.
     */
    public String debug() {
        return kd.inorderPrint();
    }

    // ----------------------------------------------------------
    /**
     * /** Print a listing of the BST in alphabetical 
     * order (inorder traversal) on
     * the names. Each city should be printed on a 
     * separate line. Each line should
     * start with the level of the current node, 
     * then be indented by 2 * level
     * spaces for a node at a given level, 
     * counting the root as level 0.
     * 
     * @return String listing the cities as specified.
     */
    public String print() {
        return bst.inorderPrint(City::display);
    }

    // --- helpers -------------------------------------------------------------
    private static boolean inRange(int v) {
        return v >= 0 && v <= MAXCOORD;
    }
}
