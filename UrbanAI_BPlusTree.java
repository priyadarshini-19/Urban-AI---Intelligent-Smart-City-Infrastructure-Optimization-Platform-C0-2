import java.util.*;

class BPlusTreeNode {
    ArrayList<Integer> keys;
    ArrayList<BPlusTreeNode> children;
    boolean isLeaf;
    BPlusTreeNode next;

    public BPlusTreeNode(boolean isLeaf) {
        this.isLeaf = isLeaf;
        keys = new ArrayList<>();
        children = new ArrayList<>();
        next = null;
    }
}

class BPlusTree {

    private int order;
    private BPlusTreeNode root;

    public BPlusTree(int order) {
        this.order = order;
        root = new BPlusTreeNode(true);
    }

    // Insert key
    public void insert(int key) {

        BPlusTreeNode rootNode = root;

        if (rootNode.keys.size() == order - 1) {

            BPlusTreeNode newRoot =
                    new BPlusTreeNode(false);

            newRoot.children.add(rootNode);

            split(newRoot, 0);

            root = newRoot;
        }

        insertNonFull(root, key);
    }

    private void insertNonFull(BPlusTreeNode node,
                               int key) {

        // Leaf node
        if (node.isLeaf) {

            int i = 0;

            while (i < node.keys.size()
                    && key > node.keys.get(i)) {
                i++;
            }

            node.keys.add(i, key);
        }

        // Internal node
        else {

            int i = 0;

            while (i < node.keys.size()
                    && key >= node.keys.get(i)) {
                i++;
            }

            if (node.children.get(i)
                    .keys.size() == order - 1) {

                split(node, i);

                if (key >= node.keys.get(i)) {
                    i++;
                }
            }

            insertNonFull(node.children.get(i),
                    key);
        }
    }

    // Split child node
    private void split(BPlusTreeNode parent,
                       int index) {

        BPlusTreeNode child =
                parent.children.get(index);

        int mid =
                (order - 1) / 2;

        BPlusTreeNode sibling =
                new BPlusTreeNode(
                        child.isLeaf);

        // Split leaf node
        if (child.isLeaf) {

            for (int i = mid;
                 i < child.keys.size();
                 i++) {

                sibling.keys.add(
                        child.keys.get(i));
            }

            while (child.keys.size() > mid) {
                child.keys.remove(mid);
            }

            sibling.next = child.next;
            child.next = sibling;

            parent.keys.add(index,
                    sibling.keys.get(0));
        }

        // Split internal node
        else {

            int promote =
                    child.keys.get(mid);

            for (int i = mid + 1;
                 i < child.keys.size();
                 i++) {

                sibling.keys.add(
                        child.keys.get(i));
            }

            for (int i = mid + 1;
                 i < child.children.size();
                 i++) {

                sibling.children.add(
                        child.children.get(i));
            }

            while (child.keys.size() > mid) {
                child.keys.remove(mid);
            }

            while (child.children.size()
                    > mid + 1) {

                child.children.remove(
                        mid + 1);
            }

            parent.keys.add(index,
                    promote);
        }

        parent.children.add(index + 1,
                sibling);

        System.out.println(
                "Node split at key: "
                        + parent.keys.get(index));
    }

    // Range Query
    public void rangeQuery(int low,
                           int high) {

        BPlusTreeNode node = root;

        while (!node.isLeaf) {
            node = node.children.get(0);
        }

        System.out.print(
                "Range Query (" +
                        low + "-" +
                        high + "): ");

        while (node != null) {

            for (int key : node.keys) {

                if (key >= low &&
                        key <= high) {

                    System.out.print(
                            key + " ");
                }
            }

            node = node.next;
        }

        System.out.println();
    }

    // Display leaf nodes
    public void displayLeaves() {

        BPlusTreeNode node = root;

        while (!node.isLeaf) {
            node = node.children.get(0);
        }

        System.out.print(
                "Leaf Nodes: ");

        while (node != null) {

            System.out.print(
                    node.keys + " -> ");

            node = node.next;
        }

        System.out.println("NULL");
    }
}

public class UrbanAI_BPlusTree {

    public static void main(String[] args) {

        BPlusTree tree =
                new BPlusTree(4);

        int[] resourceIDs = {
                100,120,150,180,
                200,220,250,
                280,300,320
        };

        for (int id : resourceIDs) {

            tree.insert(id);

            System.out.println(
                    "Inserted: " + id);
        }

        System.out.println();

        tree.displayLeaves();

        tree.rangeQuery(100,200);
    }
}