package Day1;


import java.util.ArrayList;
import java.util.Collections;

public class RosterSorting {
    public static void main(String[] args) {

        ArrayList<String> learners = new ArrayList<>();

        learners.add("Priya");
        learners.add("Arun");
        learners.add("Divya");
        learners.add("Karthick");
        learners.add("Nila");

        Collections.sort(learners);

        System.out.println("Sorted Learners:");

        for (String name : learners) {
            System.out.println(name);
        }
    }
}

