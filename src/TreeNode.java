
public class TreeNode {

    private Contact contact;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(Contact contact) {
        this.contact = contact;
        this.left = null;
        this.right = null;
    }

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public TreeNode getLeft() {
        return left;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    public TreeNode getRight() {
        return right;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }
}
