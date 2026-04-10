public class BinaryTree<E extends Comparable<E>> {

    private class Node {
        E data;
        Node left, right;

        Node(E data) {
            this.data = data;
        }
    }

    private Node root;

    public void insert(E value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node current, E value) {
        if (current == null) return new Node(value);

        if (value.compareTo(current.data) < 0)
            current.left = insertRec(current.left, value);
        else
            current.right = insertRec(current.right, value);

        return current;
    }

    public E search(E value) {
        Node result = searchRec(root, value);
        return (result == null) ? null : result.data;
    }

    private Node searchRec(Node current, E value) {
        if (current == null || current.data.compareTo(value) == 0)
            return current;

        if (value.compareTo(current.data) < 0)
            return searchRec(current.left, value);
        else
            return searchRec(current.right, value);
    }

    public void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(Node node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.println(node.data);
            inOrderRec(node.right);
        }
    }
}
/*
=====================================================
REFERENCIA BST:

https://www.geeksforgeeks.org/binary-search-tree-data-structure/

También:
https://visualgo.net/en/bst

Ambas explican inserción, búsqueda y recorrido in-order.
=====================================================
*/
