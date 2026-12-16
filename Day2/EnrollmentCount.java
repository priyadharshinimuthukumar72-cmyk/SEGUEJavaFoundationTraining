package Day2;


import java.util.HashMap;

public class EnrollmentCount {
    public static void main(String[] args) {

        String[] courses = {
            "Java", "Python", "Java", "SQL", "Python"
        };

        HashMap<String, Integer> count = new HashMap<>();

        for (String course : courses) {

            if (count.containsKey(course)) {
                count.put(course, count.get(course) + 1);
            } else {
                count.put(course, 1);
            }
        }

        System.out.println("Course Enrollment Count:");

        for (String course : count.keySet()) {
            System.out.println(course + " - " + count.get(course));
        }
    }
}
