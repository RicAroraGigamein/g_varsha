// // public class BST_2_Traversal {
    
// // }


// // // // Operations

// // // // Insertion

// // // // Compare new value with root.

// // // // If smaller → go to left subtree.

// // // // If larger → go to right subtree.

// // // // Repeat until you find an empty spot.

// // // // Deletion

// // // // Three cases:

// // // // Node has no child (leaf node): Simply delete it.

// // // // Node has one child: Replace node with its child.

// // // // Node has two children: Replace node with inorder successor (smallest in right subtree).

// // // class Node {
// // //     int key;
// // //     Node left, right;

// // //     public Node(int item) {
// // //         key = item;
// // //         left = right = null;
// // //     }
// // // }

// // // class BST {
// // //     Node root;

// // //     BST() {
// // //         root = null;
// // //     }

// // //     // Insert a new key
// // //     Node insert(Node root, int key) {
// // //         if (root == null) {
// // //             root = new Node(key);
// // //             return root;
// // //         }

// // //         if (key < root.key) {
// // //             root.left = insert(root.left, key);
// // //         } else if (key > root.key) {
// // //             root.right = insert(root.right, key);
// // //         }

// // //         return root;
// // //     }

// // //     // Delete a key
// // //     Node delete(Node root, int key) {
// // //         if (root == null) return root;

// // //         // Search key
// // //         if (key < root.key) {
// // //             root.left = delete(root.left, key);
// // //         } else if (key > root.key) {
// // //             root.right = delete(root.right, key);
// // //         } else {
// // //             // Case 1: No child
// // //             if (root.left == null && root.right == null) {
// // //                 return null;
// // //             }
// // //             // Case 2: One child
// // //             else if (root.left == null) {
// // //                 return root.right;
// // //             } else if (root.right == null) {
// // //                 return root.left;
// // //             }
// // //             // Case 3: Two children → get inorder successor
// // //             root.key = minValue(root.right);
// // //             root.right = delete(root.right, root.key);
// // //         }
// // //         return root;
// // //     }

// // //     // Helper to find minimum value (used for inorder successor)
// // //     int minValue(Node root) {
// // //         int minv = root.key;
// // //         while (root.left != null) {
// // //             minv = root.left.key;
// // //             root = root.left;
// // //         }
// // //         return minv;
// // //     }

// // //     // Inorder traversal (sorted order)
// // //     void inorder(Node root) {
// // //         if (root != null) {
// // //             inorder(root.left);
// // //             System.out.print(root.key + " ");
// // //             inorder(root.right);
// // //         }
// // //     }

// // //     // Main Runner
// // //     public static void main(String[] args) {
// // //         BST tree = new BST();

// // //         /* Insert nodes */
// // //         tree.root = tree.insert(tree.root, 50);
// // //         tree.insert(tree.root, 30);
// // //         tree.insert(tree.root, 20);
// // //         tree.insert(tree.root, 40);
// // //         tree.insert(tree.root, 70);
// // //         tree.insert(tree.root, 60);
// // //         tree.insert(tree.root, 80);

// // //         System.out.println("Inorder traversal of the BST:");
// // //         tree.inorder(tree.root);
// // //         System.out.println();

// // //         /* Delete node */
// // //         System.out.println("\nDelete 20 (leaf node)");
// // //         tree.root = tree.delete(tree.root, 20);
// // //         tree.inorder(tree.root);
// // //         System.out.println();

// // //         System.out.println("\nDelete 30 (one child)");
// // //         tree.root = tree.delete(tree.root, 30);
// // //         tree.inorder(tree.root);
// // //         System.out.println();

// // //         System.out.println("\nDelete 50 (two children)");
// // //         tree.root = tree.delete(tree.root, 50);
// // //         tree.inorder(tree.root);
// // //         System.out.println();
// // //     }
// // // }

// // class Node {
// //     int key;
// //     Node left, right;

// //     public Node(int item) {
// //         key = item;
// //         left = right = null;
// //     }
// // }

// // class BST {
// //     Node root;

// //     BST() {
// //         root = null;
// //     }

// //     // Insert a key into BST
// //     Node insert(Node root, int key) {
// //         if (root == null) {
// //             root = new Node(key);
// //             return root;
// //         }
// //         if (key < root.key) {
// //             root.left = insert(root.left, key);
// //         } else if (key > root.key) {
// //             root.right = insert(root.right, key);
// //         }
// //         return root;
// //     }

// //     // Delete a key from BST
// //     Node delete(Node root, int key) {
// //         if (root == null) return root;

// //         if (key < root.key) {
// //             root.left = delete(root.left, key);
// //         } else if (key > root.key) {
// //             root.right = delete(root.right, key);
// //         } else {
// //             // Case 1: Leaf node
// //             if (root.left == null && root.right == null) {
// //                 return null;
// //             }
// //             // Case 2: One child
// //             else if (root.left == null) {
// //                 return root.right;
// //             } else if (root.right == null) {
// //                 return root.left;
// //             }
// //             // Case 3: Two children → inorder successor
// //             root.key = minValue(root.right);
// //             root.right = delete(root.right, root.key);
// //         }
// //         return root;
// //     }

// //     // Find min value (inorder successor)
// //     int minValue(Node root) {
// //         int minv = root.key;
// //         while (root.left != null) {
// //             minv = root.left.key;
// //             root = root.left;
// //         }
// //         return minv;
// //     }
// //     // Inorder (L → Root → R)
// //     // Inorder Traversal
// //     void inorder(Node root) {
// //         if (root != null) {
// //             inorder(root.left);
// //             System.out.print(root.key + " ");
// //             inorder(root.right);
// //         }
// // //     }
// // //     Preorder (Root → L → R)

// // // Root → Left subtree → Right subtree

// // // Used for copying/cloning a tree.

// // // Postorder (L → R → Root)

// // // Left subtree → Right subtree → Root

// // // Used for deleting a tree safely.

// //     // Build BST from array
// //     void buildFromArray(int[] arr) {
// //         for (int val : arr) {
// //             root = insert(root, val);
// //         }
// //     }

// //     // Main Runner
// //     public static void main(String[] args) {
// //         BST tree = new BST();

// //         // Step 1: Build BST from array
// //         int[] arr = {50, 30, 20, 40, 70, 60, 80};
// //         tree.buildFromArray(arr);

// //         System.out.println("Inorder traversal after building BST from array:");
// //         tree.inorder(tree.root);
// //         System.out.println();

        
// //     }
// // }

// // leetcode 100
// class TreeNode {
//     int val;
//     TreeNode left, right;

//     TreeNode(int val) {
//         this.val = val;
//         left = right = null;
//     }
// }

// public class BST_2_Traversal {

//     public static boolean isSameTree(TreeNode p, TreeNode q) {
//         // Case 1: both are null
//         if (p == null && q == null) {
//             return true;
//         }

//         // Case 2: one is null but other isn't
//         if (p == null || q == null) {
//             return false;
//         }

//         // Case 3: values are different
//         if (p.val != q.val) {
//             return false;
//         }

//         // Case 4: check left and right subtrees
//         return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
//     }

//     public static void main(String[] args) {
//         // Example 1: same trees
//         TreeNode p = new TreeNode(1);
//         p.left = new TreeNode(2);
//         p.right = new TreeNode(3);

//         TreeNode q = new TreeNode(1);
//         q.left = new TreeNode(2);
//         q.right = new TreeNode(3);

//         System.out.println("Tree 1 and Tree 2 same? " + isSameTree(p, q)); // true

//         // Example 2: different trees
//         TreeNode r = new TreeNode(1);
//         r.left = new TreeNode(2);

//         TreeNode s = new TreeNode(1);
//         s.right = new TreeNode(2);

//         System.out.println("Tree 3 and Tree 4 same? " + isSameTree(r, s)); // false
//     }
// }


//leetcode 101
class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class BST_2_Traversal {

    public static boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return isMirror(root.left, root.right);
    }

    private static boolean isMirror(TreeNode t1, TreeNode t2) {
        // Both null → symmetric
        if (t1 == null && t2 == null) return true;

        // One null → not symmetric
        if (t1 == null || t2 == null) return false;

        // Values must match & subtrees must be mirror
        return (t1.val == t2.val) &&
               isMirror(t1.left, t2.right) &&
               isMirror(t1.right, t2.left);
    }

    public static void main(String[] args) {
        // Example 1: Symmetric tree
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(2);
        root1.left.left = new TreeNode(3);
        root1.left.right = new TreeNode(4);
        root1.right.left = new TreeNode(4);
        root1.right.right = new TreeNode(3);

        System.out.println("Tree 1 Symmetric? " + isSymmetric(root1)); // true

        // Example 2: Not symmetric
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(2);
        root2.left.right = new TreeNode(3);
        root2.right.right = new TreeNode(3);

        System.out.println("Tree 2 Symmetric? " + isSymmetric(root2)); // false
    }
}

