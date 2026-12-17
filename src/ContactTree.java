
public class ContactTree {

    private TreeNode root;
    private int visitedNodes;

    public ContactTree() {
        root = null;
        visitedNodes = 0;
    }

    // Insert a contact into the tree
    public boolean insert(Contact contact) {
        int previousSize = size();
        root = insertRecursive(root, contact);
        return size() > previousSize;
    }

    private TreeNode insertRecursive(TreeNode current, Contact contact) {

        if (current == null) {
            return new TreeNode(contact);
        }

        int comparison = contact.getName().compareTo(
                current.getContact().getName());

        if (comparison < 0) {
            current.setLeft(insertRecursive(current.getLeft(), contact));
        } else if (comparison > 0) {
            current.setRight(insertRecursive(current.getRight(), contact));
        }

        return current;
    }

    // Find a contact by name
    public Contact find(String name) {
        visitedNodes = 0;
        Contact result = findRecursive(root, name);

        System.out.println("Visited nodes: " + visitedNodes);

        return result;
    }

    private Contact findRecursive(TreeNode current, String name) {

        if (current == null) {
            return null;
        }

        visitedNodes++;

        int comparison = name.compareTo(
                current.getContact().getName());

        if (comparison == 0) {
            return current.getContact();
        }

        if (comparison < 0) {
            return findRecursive(current.getLeft(), name);
        }

        return findRecursive(current.getRight(), name);
    }

    // Delete a contact by name
    public boolean delete(String name) {
        int previousSize = size();
        root = deleteRecursive(root, name);
        return size() < previousSize;
    }

    private TreeNode deleteRecursive(TreeNode current, String name) {

        if (current == null) {
            return null;
        }

        int comparison = name.compareTo(
                current.getContact().getName());

        if (comparison < 0) {
            current.setLeft(deleteRecursive(current.getLeft(), name));
        } else if (comparison > 0) {
            current.setRight(deleteRecursive(current.getRight(), name));
        } else {

            // Case 1: No children
            if (current.getLeft() == null &&
                    current.getRight() == null) {
                return null;
            }

            // Case 2: One child
            if (current.getLeft() == null) {
                return current.getRight();
            }

            if (current.getRight() == null) {
                return current.getLeft();
            }

            // Case 3: Two children
            TreeNode successor = findMinimum(current.getRight());

            current.setContact(successor.getContact());

            current.setRight(deleteRecursive(
                    current.getRight(),
                    successor.getContact().getName()));
        }

        return current;
    }

    // Find the smallest node in a subtree
    private TreeNode findMinimum(TreeNode current) {

        while (current.getLeft() != null) {
            current = current.getLeft();
        }

        return current;
    }

    // Print contacts in alphabetical order
    public void printInOrder() {
        printInOrderRecursive(root);
    }

    private void printInOrderRecursive(TreeNode current) {

        if (current != null) {
            printInOrderRecursive(current.getLeft());
            System.out.println(current.getContact());
            printInOrderRecursive(current.getRight());
        }
    }

    // Print contacts in preorder
    public void printPreOrder() {
        printPreOrderRecursive(root);
    }

    private void printPreOrderRecursive(TreeNode current) {

        if (current != null) {
            System.out.println(current.getContact());
            printPreOrderRecursive(current.getLeft());
            printPreOrderRecursive(current.getRight());
        }
    }

    // Return the number of contacts
    public int size() {
        return sizeRecursive(root);
    }

    private int sizeRecursive(TreeNode current) {

        if (current == null) {
            return 0;
        }

        return 1 + sizeRecursive(current.getLeft())
                + sizeRecursive(current.getRight());
    }

    // Return the height of the tree
    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(TreeNode current) {

        if (current == null) {
            return -1;
        }

        int leftHeight = heightRecursive(current.getLeft());
        int rightHeight = heightRecursive(current.getRight());

        return 1 + Math.max(leftHeight, rightHeight);
    }

    // Print contacts starting with a prefix
    public void printByPrefix(String prefix) {
        printByPrefixRecursive(root, prefix);
    }

    private void printByPrefixRecursive(
            TreeNode current, String prefix) {

        if (current != null) {
            printByPrefixRecursive(current.getLeft(), prefix);

            if (current.getContact().getName().startsWith(prefix)) {
                System.out.println(current.getContact());
            }

            printByPrefixRecursive(current.getRight(), prefix);
        }
    }
}
