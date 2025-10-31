//二叉搜索
class BinarySearchTree {
    Node root;
    //节点
    class Node {
        //存储节点的键值
        String key;
        //声明左子节点和右子节点
        Node left, right;
        //构造函数
        public Node(String item) {
            //将构造函数的参数赋值给成员变量
            key = item;
            //左右子节点初始化
            left = right = null;
        }
    }

    // 插入节点
    public void insert(String key) {
        //向二叉搜索树中插入一个新的键
        root = insertRec(root, key);
    }
    //调用递归辅助方法insertRec来插入新节点
    private Node insertRec(Node root, String key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }
        if (key.compareTo(root.key) < 0) {
            root.left = insertRec(root.left, key);
        } else if (key.compareTo(root.key) > 0) {
            root.right = insertRec(root.right, key);
        }
        return root;
    }

    // 查找节点
    public boolean search(String key) {
        return searchRec(root, key) != null;
    }

    private Node searchRec(Node root, String key) {
        if (root == null || root.key.equals(key)) {
            return root;
        }
        if (key.compareTo(root.key) < 0) {
            return searchRec(root.left, key);
        }
        return searchRec(root.right, key);
    }
}
