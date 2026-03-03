import java.util.function.Consumer;

/**
 * KD-tree over City points.
 * <p>
 * Rules:
 * <ul>
 *   <li>Insert: equals go RIGHT on the current split axis.</li>
 *   <li>Delete: replace with MIN from RIGHT subtree on the current axis.
 *       If multiple equal mins exist, choose the one encountered first in a
 *       preorder traversal (root, then left, then right).</li>
 *   <li>Range search: PREORDER output, left-first; strict-left / non-strict-
 *       right pruning on borders (because equals live on the RIGHT).</li>
 *   <li>Inorder print: "level" then 2*level spaces then "Name (x, y)" with no
 *       indentation before the level of the root.</li>
 * </ul>
 * @author alexanderhuang
 * @version fall 2025
 */
public class KDTree {
    /** Node in the KD-tree storing a City and child pointers. */
    private static class Node {
        City city;
        Node left;
        Node right;

        Node(City c) { city = c; }
    }

    /** Result structure for delete operations. */
    public static class DeleteResult {
        /** Result structure for delete operations. */
        public final String name;
        /** Result structure for delete operations. */
        public final int visited;
        /** Result structure for delete operations. */
        public final boolean removed;

        /**
         * DeleteResult constructor
         *
         * @param name name of this
         * @param visited int visited
         * @param removed boolean removed
         */
        DeleteResult(String name, int visited, boolean removed) {
            this.name = name;
            this.visited = visited;
            this.removed = removed;
        }
    }

    /** Result structure for range search operations. */
    public static class RangeResult {
        /** Result structure for range search operations. */
        public final String list;
        /** Result structure for range search operations. */
        public final int visited;

        /**
         * RangeResult constructor
         *
         * @param list list of this
         * @param visited int visited
         */
        RangeResult(String list, int visited) {
            this.list = list;
            this.visited = visited;
        }
    }

    private Node root;

    /** Clears the entire KD-tree. */
    public void clear() { root = null; }

    /**
     * Inserts a new City into the KD-tree.
     *
     * @param c city to insert
     */
    public void insert(City c) {
        root = insert(root, c, 0);
    }

    private Node insert(Node n, City c, int depth) {
        if (n == null) return new Node(c);
        int axis = levelModTwo(depth); // 0=x, 1=y
        int pv = (axis == 0) ? c.getX() : c.getY();
        int nv = (axis == 0) ? n.city.getX() : n.city.getY();
        if (pv < nv) n.left = insert(n.left, c, levelPlusOne(depth));
        else n.right = insert(n.right, c, levelPlusOne(depth)); 
        return n;
    }

    /**
     * Checks if a city with given coordinates exists in the tree.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     * @return true if found, false otherwise
     */
    public boolean containsCoord(int x, int y) {
        return findByCoord(x, y) != null;
    }

    /**
     * Finds and returns the City at the given coordinates.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     * @return City if found, else null
     */
    public City findByCoord(int x, int y) {
        Node n = root;
        int depth = 0;
        while (n != null) {
            City c = n.city;
            if (c.getX() == x && c.getY() == y) return c;
            int axis = levelModTwo(depth);
            int pv = (axis == 0) ? x : y;
            int nv = (axis == 0) ? c.getX() : c.getY();
            n = (pv < nv) ? n.left : n.right;  // equals → RIGHT
            depth++;
        }
        return null;
    }
    private int levelPlusOne(int level) {
        return level + 1;
    }
    
    private int levelModTwo(int level) {
        return level % 2;
    }
    /**
     * Deletes a City by coordinates.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     * @return DeleteResult with name, visit count, and removal status
     */
    public DeleteResult deleteByCoord(int x, int y) {
        int[] visited = {0};
        String[] name = {null};
        root = deleteHelper(root, x, y, 0, visited, name);
        return new DeleteResult(name[0], visited[0], name[0] != null);
    }

    private Node deleteHelper(Node node, int x, int y, int level,
                              int[] visited, String[] name) {
        if (node == null) return null;
        visited[0]++;

        if (node.city.getX() == x && node.city.getY() == y) {
            name[0] = node.city.getName();

            if (node.right != null) {
                Node min = findMinimumNode(node.right, 
                        levelModTwo(level), levelPlusOne(level), visited);
                node.city = min.city;
                node.right = deleteHelper(node.right,
                    min.city.getX(), min.city.getY(),
                    levelPlusOne(level), visited, new String[1]);
            }
            else if (node.left != null) {
                Node min = findMinimumNode(node.left, 
                        levelModTwo(level), levelPlusOne(level), visited);
                node.city = min.city;
                node.right = deleteHelper(node.left,
                    min.city.getX(), min.city.getY(),
                    levelPlusOne(level), visited, new String[1]);
                node.left = null;
            }
            else {
                return null;
            }
            return node;
        }

        boolean useX = (levelModTwo(level) == 0);
        int nodeCoord = useX ? node.city.getX() : node.city.getY();
        int searchCoord = useX ? x : y;

        if (searchCoord < nodeCoord) {
            node.left = deleteHelper(node.left, x, y,
                    levelPlusOne(level), visited, name);
        } 
        else {
            node.right = deleteHelper(node.right, x, y,
                    levelPlusOne(level), visited, name);
        }
        return node;
    }
    
    /**
     * Finds node with MIN value on targetAxis in this subtree.
     * Preorder tie-break: prefer root, then left, then right.
     */
    private Node findMinimumNode(Node node, int targetAxis, 
            int level, int[] visited) {
        if (node == null) return null;
        visited[0]++;

        int currentAxis = levelModTwo(level);

        if (currentAxis == targetAxis) {
            Node best = node; // prefer root on ties
            Node leftBest = findMinimumNode(node.left, targetAxis, 
                    levelPlusOne(level), visited);
            return betterMin(targetAxis, best, leftBest);
        } 
        else {
            Node best = node;
            Node leftBest = findMinimumNode(node.left, targetAxis, 
                    levelPlusOne(level), visited);
            best = betterMin(targetAxis, best, leftBest);
            Node rightBest = findMinimumNode(node.right, targetAxis, 
                    levelPlusOne(level), visited);
            best = betterMin(targetAxis, best, rightBest);
            return best;
        }
    }


    private Node betterMin(int axis, Node a, Node b) {
        if (b == null) return a;
        if (a == null) return b;
        int av = (axis == 0) ? a.city.getX() : a.city.getY();
        int bv = (axis == 0) ? b.city.getX() : b.city.getY();
        if (bv < av) return b;
        else return a;
    }

    /**
     * Performs a circular range search.
     *
     * @param qx query x
     * @param qy query y
     * @param r  radius
     * @return RangeResult with list and visited count
     */
    public RangeResult rangeSearch(int qx, int qy, int r) {
        StringBuilder sb = new StringBuilder();
        int[] visited = {0};
        rangeRec(root, 0, qx, qy, r, sb, visited);
        return new RangeResult(sb.toString(), visited[0]);
    }

    /**
     * PREORDER (visit → left → right) ensures output order matches
     * the validator. Border pruning:
     * <ul>
     *   <li>Left:  (qv - r) &lt;  nv (strict)</li>
     *   <li>Right: (qv + r) ≥ nv (non-strict)</li>
     * </ul>
     */
    private void rangeRec(Node n, int depth, int qx, int qy, int r,
                          StringBuilder sb, int[] visited) {
        if (n == null) return;
        visited[0]++;

        long dx = (long) n.city.getX() - qx;
        long dy = (long) n.city.getY() - qy;
        if (dx * dx + dy * dy <= 1L * r * r) {
            if (sb.length() > 0) sb.append('\n');
            sb.append(n.city.display());
        }

        int axis = levelModTwo(depth);
        int nv = (axis == 0) ? n.city.getX() : n.city.getY();
        int qv = (axis == 0) ? qx : qy;

        if (qv - r < nv)
            rangeRec(n.left, levelPlusOne(depth), qx, 
                    qy, r, sb, visited);
        if (qv + r >= nv)
            rangeRec(n.right, levelPlusOne(depth), qx, 
                    qy, r, sb, visited);
    }

    /**
     * Applies a function to each City in preorder.
     *
     * @param visitor consumer function to apply
     */
    public void forEach(Consumer<City> visitor) {
        preorder(root, visitor);
    }

    private void preorder(Node n, Consumer<City> v) {
        if (n == null) return;
        v.accept(n.city);
        preorder(n.left, v);
        preorder(n.right, v);
    }

    /**
     * Returns a formatted inorder printout of the KD-tree.
     *
     * @return formatted string representation
     */
    public String inorderPrint() {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        inorder(root, 0, sb);
        return sb.toString();
    }

    private void inorder(Node n, int level, StringBuilder sb) {
        if (n == null) return;
        inorder(n.left, levelPlusOne(level), sb);
        sb.append(level);
        for (int i = 0; i < 2 * level; i++) sb.append(' ');
        sb.append(n.city.display()).append('\n');
        inorder(n.right, levelPlusOne(level), sb);
    }
}