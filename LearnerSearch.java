package Day1;

import java.util.HashMap;

public class LearnerSearch {
    public static void main(String[] args) {

        HashMap<Integer, String> learners = new HashMap<>();

        learners.put(101, "Priya");
        learners.put(102, "Arun");
        learners.put(103, "Divya");
        learners.put(104, "Karthick");
        learners.put(105, "Nila");

        int searchId = 103;

        if (learners.containsKey(searchId)) {
            System.out.println("Learner Found: " +
                    learners.get(searchId));
        } else {
            System.out.println("Learner Not Found");
        }
    }
}

