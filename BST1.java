
public class BST1 {
class Node {
 int key;
 Node left, right;

 public Node(int item) {
   key = item;
   left = right = null;
 }
}

Node root;

BinarySearchTree() {
 root = null;
}

void insert(int key) {
 root = insertKey(root, key);
}

// Insert key in the tree
Node insertKey(Node root, int key) {
 // Return a new node if the tree is empty
 if (root == null) {
   root = new Node(key);
   return root;
 }

 // Traverse to the right place and insert the node
 if (key < root.key)
   root.left = insertKey(root.left, key);
 else if (key > root.key)
   root.right = insertKey(root.right, key);

 return root;
}

void inorder() {
 inorderRec(root);
}

// Inorder Traversal
void inorderRec(Node root) {
 if (root != null) {
   inorderRec(root.left);
   System.out.print(root.key + " -> ");
   inorderRec(root.right);
 }
}

void deleteKey(int key) {
 root = deleteRec(root, key);
}

Node deleteRec(Node root, int key) {
 // Return if the tree is empty
 if (root == null)
   return root;

 // Find the node to be deleted
 if (key < root.key)
   root.left = deleteRec(root.left, key);
 else if (key > root.key)
   root.right = deleteRec(root.right, key);
 else {
   // If the node is with only one child or no child
   if (root.left == null)
     return root.right;
   else if (root.right == null)
     return root.left;

   // If the node has two children
   // Place the inorder successor in position of the node to be deleted
   root.key = minValue(root.right);

   // Delete the inorder successor
   root.right = deleteRec(root.right, root.key);
 }

 return root;
}

// Find the inorder successor
int minValue(Node root) {
 int minv = root.key;
 while (root.left != null) {
   minv = root.left.key;
   root = root.left;
 }
 return minv;
}

// Driver Program to test above functions
public static void main(String[] args) {
 BST1 tree = new BST1();

tree.insert(70);
tree.insert(52);
tree.insert(40);
tree.insert(60);
tree.insert(31);
tree.insert(48);
tree.insert(42);
tree.insert(50);
tree.insert(91);
tree.insert(85);
tree.insert(95);
tree.insert(92);
tree.insert(103);
tree.insert(99);
 System.out.print("Inorder traversal: ");
tree.inorder();

 System.out.println("\n\nAfter deleting 10");
 tree.deleteKey(10);
 System.out.print("Inorder traversal: ");
tree.inorder();
}
}