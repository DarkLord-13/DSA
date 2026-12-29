class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {

        if (root == null) return null;

        // Stage 1: Search for the node
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else { 
            // Stage 2: Node found

            // Case 1 and 2: At most one child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // Case 3: Two children

            // Find inorder successor
            TreeNode successor = root.right;

            while (successor.left != null) {
                successor = successor.left;
            }

            // Replace current node's value
            root.val = successor.val;

            // Delete the original successor
            root.right = deleteNode(root.right, successor.val);
        }

        return root;
    }
}