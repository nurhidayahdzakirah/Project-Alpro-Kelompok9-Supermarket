package SupermarketProject;

public class SupermarketBST {

    static class Node {
        Produk data;
        Node left, right;

        Node(Produk data) {
            this.data = data;
            left = right = null;
        }
    }

    private Node root;

    public void insert(Produk data) {

        root = insertRec(root, data);
    }

    private Node insertRec(Node root, Produk data) {

        if (root == null) {
            return new Node(data);
        }

        if (data.id < root.data.id) {
            root.left = insertRec(root.left, data);

        } else if (data.id > root.data.id) {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    public Produk search(int id) {

        Node hasil = searchRec(root, id);
        return hasil != null ? hasil.data : null;
    }

    private Node searchRec(Node root, int id) {

        if (root == null || root.data.id == id) {
            return root;
        }

        if (id < root.data.id) {
            return searchRec(root.left, id);
        }

        return searchRec(root.right, id);
    }

    public void inorder() {

        inorderRec(root);
    }

    private void inorderRec(Node root) {

        if (root != null) {

            inorderRec(root.left);
            System.out.println("ID: " + root.data.id + " | Kode: " + root.data.kode + " | Nama: " + root.data.nama + " | Harga: Rp" + root.data.harga);
            inorderRec(root.right);
        }
    }

    public Produk predecessor(int id) {
        Node current = searchRec(root, id);

        if (current == null) {
            return null;
        }

        if (current.left != null) {
            Node temp = current.left;

            while (temp.right != null) {
                temp = temp.right;
            }

            return temp.data;
        }

        Node ancestor = root;
        Node predecessor = null;

        while (ancestor != current) {

            if (id > ancestor.data.id) {

                predecessor = ancestor;
                ancestor = ancestor.right;

            } else {

                ancestor = ancestor.left;
            }
        }

        return predecessor != null ? predecessor.data : null;
    }

    public Produk successor(int id) {

        Node current = searchRec(root, id);

        if (current == null) {
            return null;
        }

        if (current.right != null) {

            Node temp = current.right;

            while (temp.left != null) {
                temp = temp.left;
            }

            return temp.data;
        }

        Node ancestor = root;
        Node successor = null;

        while (ancestor != current) {

            if (id < ancestor.data.id) {

                successor = ancestor;
                ancestor = ancestor.left;

            } else {

                ancestor = ancestor.right;
            }
        }

        return successor != null ? successor.data : null;
    }
}
