package Day2;

import java.util.*;

public class CoursePrerequisites {

    public static void main(String[] args) {

        Map<String, List<String>> graph = new HashMap<>();

        graph.put("Java Basics", new ArrayList<>());
        graph.put("Advanced Java", new ArrayList<>());
        graph.put("Spring Boot", new ArrayList<>());

        graph.get("Java Basics").add("Advanced Java");
        graph.get("Advanced Java").add("Spring Boot");

        Map<String, Integer> degree = new HashMap<>();

        for (String course : graph.keySet()) {
            degree.put(course, 0);
        }

        for (String course : graph.keySet()) {
            for (String next : graph.get(course)) {
                degree.put(next, degree.get(next) + 1);
            }
        }

        Queue<String> queue = new LinkedList<>();

        for (String course : degree.keySet()) {
            if (degree.get(course) == 0) {
                queue.add(course);
            }
        }

        System.out.println("Course Order:");

        while (!queue.isEmpty()) {

            String course = queue.poll();
            System.out.println(course);

            for (String next : graph.get(course)) {

                degree.put(next, degree.get(next) - 1);

                if (degree.get(next) == 0) {
                    queue.add(next);
                }
            }
        }
    }
}
