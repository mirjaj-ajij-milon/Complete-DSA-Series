
import java.util.ArrayList;

public class HeightOfTree {

    public HeightOfTree() {
    }

    static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static int height(Node root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public static int countTree(Node root) {
        if (root == null) {
            return 0;
        }
        int leftCount = countTree(root.left);
        int righCount = countTree(root.right);

        return leftCount + righCount + 1;
    }

    public static int sumOfNode(Node root) {
        if (root == null) {
            return 0;
        }

        int leftSum = sumOfNode(root.left);
        int rightSum = sumOfNode(root.right);

        return leftSum + rightSum + root.data;
    }

    public static int treeDiameter1(Node root) { // O(n^2)
        if (root == null) {
            return 0;
        }

        int ld = treeDiameter1(root.left);
        int lh = height(root.left);
        int rd = treeDiameter1(root.right);
        int rh = height(root.right);

        int passRootDia = lh + rh + 1;

        int leftRightMaxDia = Math.max(ld, rd);

        return Math.max(passRootDia, leftRightMaxDia);
    }

    static class Info { // Cal diam 

        int diam;
        int ht;

        Info(int diam, int ht) {
            this.diam = diam;
            this.ht = ht;
        }
    }

    public static Info treeDiam2(Node root) {  // O(n)
        if (root == null) {
            return new Info(0, 0);
        }

        Info leftInfo = treeDiam2(root.left);
        Info rightInfo = treeDiam2(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        return new Info(diam, ht);
    }

    public static boolean isIdentical(Node node, Node subRoot) {
        if (node == null && subRoot == null) {
            return true;
        } else if (node == null || subRoot == null || node.data != subRoot.data) {
            return false;
        }

        if (!isIdentical(node.left, subRoot.left)) {
            return false;
        }

        if (!isIdentical(node.right, subRoot.right)) {
            return false;
        }

        return true;
    }

    public static boolean isSubtree(Node root, Node subRoot) {
        if (root == null) {
            return false;
        }
        if (root.data == subRoot.data) {
            boolean identical = isIdentical(root, subRoot);
            if (identical) {
                return true;
            }
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    public static void kthLevelOfTree(Node root, int level, int k) {
        if (root == null) {
            return;
        }

        if (level == k) {
            System.out.print(root.data + " ");
            return;
        }

        kthLevelOfTree(root.left, level + 1, k);
        kthLevelOfTree(root.right, level + 1, k);
    }

    public static Node lowestCommonAncester(Node root, int n1, int n2) {
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        int i = 0;
        for (; i < path1.size() && i < path2.size(); i++) {
            if (path1.get(i) != path2.get(i)) {
                break;
            }
        }

        Node LCA = path1.get(i - 1); // last common ancester/ last common node of path
        return LCA;
    }

    // Lowest common Ancester helper FNX
    public static boolean getPath(Node root, int n, ArrayList<Node> path) {
        if (root == null) {
            return false;
        }

        path.add(root);

        if (root.data == n) {
            return true;
        }

        boolean foundNodeInLeft = getPath(root.left, n, path);
        boolean foundNodeInRight = getPath(root.right, n, path);

        if (foundNodeInLeft || foundNodeInRight) {
            return true;
        }

        path.remove(path.size() - 1); // last node that is not match to n then remove form path
        return false;
    }

    public static Node loweatCommonAncester2(Node root, int n1, int n2) {
        if (root == null) {
            return null;
        }

        if (root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca = loweatCommonAncester2(root.left, n1, n2);
        Node rightLca = loweatCommonAncester2(root.right, n1, n2);

        if (leftLca == null) {
            return rightLca;
        }

        if (rightLca == null) {
            return leftLca;
        }

        // When both leftLca and rightLca not null the return root node it self
        return root;
    }

    // helper func for mindistbwto node 
    public static int lcaToNodeDist(Node root, int n) { // root is the lca . this func take this lca as a root
        if (root == null) {
            return -1; // node dosn't exist
        }

        if (root.data == n) {
            return 0;
        }

        int leftDist = lcaToNodeDist(root.left, n);
        int rightDist = lcaToNodeDist(root.right, n);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        } else if (rightDist == -1) {
            return leftDist + 1;
        } else {
            return rightDist + 1;
        }
    }

    public static int minDistBwTwoNode(Node root, int n1, int n2) {
        Node lca = loweatCommonAncester2(root, n1, n2);

        int dist1 = lcaToNodeDist(lca, n1);
        int dist2 = lcaToNodeDist(lca, n2);

        return dist1 + dist2;
    }

    public static int KthAncester(Node root, int n, int k) {
        if (root == null) {
            return -1;
        }

        if (root.data == n) {
            return 0;
        }

        int leftDist = KthAncester(root.left, n, k);
        int rightDist = KthAncester(root.right, n, k);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        }

        int max = Math.max(leftDist, rightDist);

        if (max + 1 == k) {
            return root.data;
        }

        return max + 1;

    }

    public static int transFormSum(Node root) {
        if (root == null) {
            return 0;
        }

        int leftSum = transFormSum(root.left);
        int rightSum = transFormSum(root.right);
        int data = root.data;

        int newLeft = root.left == null ? 0 : root.left.data;
        int newRight = root.right == null ? 0 : root.right.data;

        root.data = (leftSum + newLeft) + (rightSum + newRight);

        return data;
    }

    public static void preOrder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String args[]) {

        /*
                      1
                     / \
                   2    3
                  / \  /  \
                 4  5  6   7
         */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        /*
               2
              / \
             4   5   
         */
        Node subTree = new Node(2);
        subTree.left = new Node(4);
        subTree.right = new Node(5);

        // System.out.println(height(root));
        // System.out.println(countTree(root));
        // System.out.println(sumOfNode(root));
        // System.out.println(treeDiam2(root).diam);
        // System.out.println(isSubtree(root, subTree));
        // int level = 1;
        // int k = 3;
        // kthLevelOfTree(root, level, k);
        int n1 = 4, n2 = 3, k = 2;
        // System.out.println(lowestCommonAncester(root, n1, n2).data);
        // System.out.println(loweatCommonAncester2(root, n1, n2).data);
        // System.out.println(minDistBwTwoNode(root, n1, n2));
        // System.out.println(KthAncester(root, n1, k));

        System.out.println(transFormSum(root));
        preOrder(root);

    }
}
