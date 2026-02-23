public class BinaryTree {
    public TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    // Insert a new player into the binary tree
    public void insert(SoccerPlayer player) {
        root = insertRec(root, player);
    }

    private TreeNode insertRec(TreeNode root, SoccerPlayer player) {
        if (root == null) {
            root = new TreeNode(player);
            return root;
        }
        if (player.rating < root.player.rating) {
            root.left = insertRec(root.left, player);
        } else if (player.rating > root.player.rating) {
            root.right = insertRec(root.right, player);
        }
        return root;
    }

    // Search for a player by name (case insensitive)
    public TreeNode searchRec(TreeNode root, String name) {
        // Ensure name comparison is case insensitive and trim spaces
        name = name.trim().toLowerCase();
        if (root == null || root.player.name.toLowerCase().equals(name)) {
            return root;
        }
        if (root.player.name.toLowerCase().compareTo(name) > 0) {
            return searchRec(root.left, name);
        }
        return searchRec(root.right, name);
    }

    // Delete a player from the binary tree
    public void delete(String name) {
        root = deleteRec(root, name);
    }

    private TreeNode deleteRec(TreeNode root, String name) {
        if (root == null) {
            return root;
        }
        if (name.compareTo(root.player.name) < 0) {
            root.left = deleteRec(root.left, name);
        } else if (name.compareTo(root.player.name) > 0) {
            root.right = deleteRec(root.right, name);
        } else {
            // Node with only one child or no child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            // Node with two children: Get the inorder successor (smallest in the right subtree)
            root.player = minValue(root.right).player;
            // Delete the inorder successor
            root.right = deleteRec(root.right, root.player.name);
        }
        return root;
    }

    private TreeNode minValue(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // Perform in-order traversal of the binary tree
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(TreeNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.player);
            inorderRec(root.right);
        }
    }
}
