package Day2;


public class LongestActivePeriod {
    public static void main(String[] args) {

        String[] activity = {
            "Active",
            "Active",
            "Inactive",
            "Active",
            "Active",
            "Active"
        };

        int currentCount = 0;
        int maxCount = 0;

        for (int i = 0; i < activity.length; i++) {

            if (activity[i].equals("Active")) {

                currentCount++;

                if (currentCount > maxCount) {
                    maxCount = currentCount;
                }

            } else {
                currentCount = 0;
            }
        }

        System.out.println("Longest Active Period: " + maxCount);
    }
}

