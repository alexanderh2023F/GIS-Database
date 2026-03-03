import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Consumer;

/**
 * binary search tree class
 * 
 * @author alexanderh sr27
 * @version fall 2025
 * @param <T> generic for city
 */
public class BST<T> {
    private static class Node<U> {
        U val;
        Node<U> left;
        Node<U> right;

        Node(U v) {
            this.val = v;
        }
    }

    private final Comparator<? super T> cmp;
    private Node<T> root;

    /**
     * bst constructor
     * 
     * @param cmp comparator
     */
    public BST(Comparator<? super T> cmp) {
        this.cmp = cmp;
    }

    /**
     * clear the tree
     */
    public void clear() {
        root = null;
    }

    /**
     * bst constructor
     * 
     * @param v generic
     */
    public void insert(T v) {
        root = insert(root, v);
    }

    private Node<T> insert(Node<T> n, T v) {
        if (n == null)
            return new Node<>(v);
        int c = cmp.compare(v, n.val);
        if (c <= 0)
            n.left = insert(n.left, v);
        else
            n.right = insert(n.right, v);
        return n;
    }

    /**
     * delete if p
     * 
     * @param p predicate
     */
    public void deleteIf(Predicate<T> p) {
        root = deleteIf(root, p);
    }

    private Node<T> deleteIf(Node<T> n, Predicate<T> p) {
        if (n == null)
            return null;
        n.left = deleteIf(n.left, p);
        n.right = deleteIf(n.right, p);
        if (p.test(n.val)) {
            if (n.left == null)
                return n.right;
            if (n.right == null)
                return n.left;
            Node<T> max = n.left;
            while (max.right != null)
                max = max.right;
            n.val = max.val;
            n.left = deleteMax(n.left);
        }
        return n;
    }

    private Node<T> deleteMax(Node<T> n) {
        if (n.right == null)
            return n.left;
        n.right = deleteMax(n.right);
        return n;
    }

    /**
     * pre order visit 
     * 
     * @param v consumer
     */
    public void preorderVisit(Consumer<T> v) {
        preorder(root, v);
    }

    private void preorder(Node<T> n, Consumer<T> v) {
        if (n == null)
            return;
        v.accept(n.val);
        preorder(n.left, v);
        preorder(n.right, v);
    }

    /**
     * in order print the tree
     * 
     * @param toLine function
     * @return a string of the tree in order
     */
    public String inorderPrint(Function<T, String> toLine) {
        StringBuilder sb = new StringBuilder();
        inorder(root, 0, toLine, sb);
        return sb.toString();
    }

    private void inorder(Node<T> n, int level, 
            Function<T, String> toLine, StringBuilder sb) {
        if (n == null)
            return;
        inorder(n.left, level + 1, toLine, sb);
        sb.append(level);
        for (int i = 0; i < 2 * level; i++)
            sb.append(' ');
        sb.append(toLine.apply(n.val)).append('\n');
        inorder(n.right, level + 1, toLine, sb);
    }
}
