package Day1;


import java.util.HashSet;

public class DuplicateEnrollment {
    public static void main(String[] args) {

        HashSet<String> enrollments = new HashSet<>();

        String[] records = {
            "101-Java",
            "102-Python",
            "103-Java",
            "101-Java",
            "104-SQL"
        };

        for (String record : records) {

            if (enrollments.contains(record)) {
                System.out.println("Duplicate Enrollment: " + record);
            } else {
                enrollments.add(record);
            }
        }
    }
}
