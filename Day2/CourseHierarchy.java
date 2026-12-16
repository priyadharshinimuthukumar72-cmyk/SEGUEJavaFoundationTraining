package Day2;


import java.util.ArrayList;

class CourseNode {
    String name;
    ArrayList<CourseNode> children = new ArrayList<>();

    CourseNode(String name) {
        this.name = name;
    }
}

public class CourseHierarchy {

    static void display(CourseNode root) {

        if (root == null) {
            return;
        }

        System.out.println(root.name);

        for (CourseNode child : root.children) {
            display(child);
        }
    }

    public static void main(String[] args) {

        CourseNode root = new CourseNode("Programming");

        CourseNode java = new CourseNode("Java");
        CourseNode python = new CourseNode("Python");

        root.children.add(java);
        root.children.add(python);

        java.children.add(new CourseNode("Advanced Java"));
        python.children.add(new CourseNode("Advanced Python"));

        display(root);
    }
}

