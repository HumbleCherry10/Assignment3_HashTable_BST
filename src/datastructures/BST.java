package datastructures;

public class BST<K extends Comparable<K>, V> {

    private Node root;
    private int size;

    private class Node {

        K key;
        V val;
        Node left;
        Node right;

        public Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }
    public void put(K key, V val) {

        Node newNode = new Node(key, val);

        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        Node current = root;

        while (true) {

            int cmp = key.compareTo(current.key);

            if (cmp < 0) {

                if (current.left == null) {
                    current.left = newNode;
                    size++;
                    return;
                }

                current = current.left;

            } else if (cmp > 0) {

                if (current.right == null) {
                    current.right = newNode;
                    size++;
                    return;
                }

                current = current.right;

            } else {
                current.val = val;
                return;
            }
        }
    }
    public V get(K key) {

        Node current = root;

        while (current != null) {

            int cmp = key.compareTo(current.key);

            if (cmp == 0)
                return current.val;

            else if (cmp < 0)
                current = current.left;

            else
                current = current.right;
        }

        return null;
    }
}