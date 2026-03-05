package task;

// BinarySearchTree.java

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {
    TreeNode root;

    private List<String> traceLog;
    private boolean tracingEnabled = false;

    public BinarySearchTree() {
        root = null;
    }

    public void enableTracing(boolean enable) {
        tracingEnabled = enable;
        if (enable) {
            traceLog = new ArrayList<>();
        }
    }

    public List<String> getTraceLog() {
        return new ArrayList<>(traceLog);
    }

    public void clearTraceLog() {
        if (traceLog != null) {
            traceLog.clear();
        }
    }

    private void tracePoint(String pointName, Object... args) {
        if (tracingEnabled) {
            StringBuilder sb = new StringBuilder(pointName);
            if (args.length > 0) {
                sb.append(": ");
                for (int i = 0; i < args.length; i++) {
                    sb.append(args[i]);
                    if (i < args.length - 1) sb.append(", ");
                }
            }
            traceLog.add(sb.toString());
        }
    }

    public void insert(int key) {
        tracePoint("INSERT_START", key);
        root = insertRec(root, key);
        tracePoint("INSERT_END", key);
    }

    private TreeNode insertRec(TreeNode node, int key) {
        tracePoint("INSERT_REC_ENTER", node == null ? "null" : node.key, key);

        if (node == null) {
            tracePoint("INSERT_NULL_NODE", key);
            TreeNode newNode = new TreeNode(key);
            tracePoint("INSERT_REC_EXIT", newNode.key);
            return newNode;
        }

        tracePoint("INSERT_COMPARE", node.key, key);

        if (key < node.key) {
            tracePoint("INSERT_GO_LEFT", node.key, key);
            node.left = insertRec(node.left, key);
        } else if (key > node.key) {
            tracePoint("INSERT_GO_RIGHT", node.key, key);
            node.right = insertRec(node.right, key);
        } else {
            tracePoint("INSERT_DUPLICATE", key);
        }

        tracePoint("INSERT_REC_EXIT", node.key);
        return node;
    }

    public boolean search(int key) {
        tracePoint("SEARCH_START", key);
        boolean result = searchRec(root, key);
        tracePoint("SEARCH_END", key, result);
        return result;
    }

    private boolean searchRec(TreeNode node, int key) {
        tracePoint("SEARCH_REC_ENTER", node == null ? "null" : node.key, key);

        if (node == null) {
            tracePoint("SEARCH_NULL_NODE", key);
            return false;
        }

        if (node.key == key) {
            tracePoint("SEARCH_FOUND", key);
            return true;
        }

        tracePoint("SEARCH_COMPARE", node.key, key);

        if (key < node.key) {
            tracePoint("SEARCH_GO_LEFT", node.key, key);
            return searchRec(node.left, key);
        } else {
            tracePoint("SEARCH_GO_RIGHT", node.key, key);
            return searchRec(node.right, key);
        }
    }

    public void delete(int key) {
        tracePoint("DELETE_START", key);
        root = deleteRec(root, key);
        tracePoint("DELETE_END", key);
    }

    private TreeNode deleteRec(TreeNode node, int key) {
        tracePoint("DELETE_REC_ENTER", node == null ? "null" : node.key, key);

        if (node == null) {
            tracePoint("DELETE_NULL_NODE", key);
            return null;
        }

        tracePoint("DELETE_COMPARE", node.key, key);

        if (key < node.key) {
            node.left = deleteRec(node.left, key);
        } else if (key > node.key) {
            node.right = deleteRec(node.right, key);
        } else {
            tracePoint("DELETE_NODE_FOUND", key);

            if (node.left == null) {
                tracePoint("DELETE_NO_LEFT_CHILD", node.key,
                        node.right == null ? "null" : node.right.key);
                return node.right;
            } else if (node.right == null) {
                tracePoint("DELETE_NO_RIGHT_CHILD", node.key,
                        node.left.key);
                return node.left;
            }

            tracePoint("DELETE_TWO_CHILDREN", node.key);
            node.key = minValue(node.right);
            tracePoint("DELETE_REPLACE_WITH_MIN", node.key);
            node.right = deleteRec(node.right, node.key);
        }

        tracePoint("DELETE_REC_EXIT", node.key);
        return node;
    }

    private int minValue(TreeNode node) {
        tracePoint("MIN_VALUE_START", node.key);
        int minv = node.key;
        while (node.left != null) {
            tracePoint("MIN_VALUE_TRAVERSE", node.key, node.left.key);
            node = node.left;
            minv = node.key;
        }
        tracePoint("MIN_VALUE_FOUND", minv);
        return minv;
    }

    public List<Integer> inorder() {
        tracePoint("TRAVERSAL_INORDER_START");
        List<Integer> result = new ArrayList<>();
        inorderRec(root, result);
        tracePoint("TRAVERSAL_INORDER_END");
        return result;
    }

    private void inorderRec(TreeNode node, List<Integer> result) {
        if (node != null) {
            tracePoint("INORDER_VISIT_LEFT", node.key);
            inorderRec(node.left, result);

            tracePoint("INORDER_PROCESS_NODE", node.key);
            result.add(node.key);

            tracePoint("INORDER_VISIT_RIGHT", node.key);
            inorderRec(node.right, result);
        }
    }

    public List<Integer> preorder() {
        tracePoint("TRAVERSAL_PREORDER_START");
        List<Integer> result = new ArrayList<>();
        preorderRec(root, result);
        tracePoint("TRAVERSAL_PREORDER_END");
        return result;
    }

    private void preorderRec(TreeNode node, List<Integer> result) {
        if (node != null) {
            tracePoint("PREORDER_PROCESS_NODE", node.key);
            result.add(node.key);

            tracePoint("PREORDER_VISIT_LEFT", node.key);
            preorderRec(node.left, result);

            tracePoint("PREORDER_VISIT_RIGHT", node.key);
            preorderRec(node.right, result);
        }
    }

    public List<Integer> postorder() {
        tracePoint("TRAVERSAL_POSTORDER_START");
        List<Integer> result = new ArrayList<>();
        postorderRec(root, result);
        tracePoint("TRAVERSAL_POSTORDER_END");
        return result;
    }

    private void postorderRec(TreeNode node, List<Integer> result) {
        if (node != null) {
            tracePoint("POSTORDER_VISIT_LEFT", node.key);
            postorderRec(node.left, result);

            tracePoint("POSTORDER_VISIT_RIGHT", node.key);
            postorderRec(node.right, result);

            tracePoint("POSTORDER_PROCESS_NODE", node.key);
            result.add(node.key);
        }
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void clear() {
        root = null;
        tracePoint("TREE_CLEARED");
    }
}