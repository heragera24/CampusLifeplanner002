import java.util.ArrayList;

public class CampusLifeApp {

    public static void main(String[] args) {

        // Create one collection that stores different types of PlanItem
        // This shows POLYMORPHISM
        ArrayList<PlanItem> list = new ArrayList<>();

        // Add different subclasses into the same list
        list.add(new Assignment("OOP Homework", 3, 4));
        list.add(new ExamPreparation("Math Exam", 5, 6));
        list.add(new ClubEvent("Chess Club", 2, 1));

        System.out.println("ALL ITEMS:");

        // Loop through the list and print information
        // Each object uses its own overridden methods
        for (PlanItem item : list) {
            System.out.println(item.getInfo());
        }

        // Mark the first item as completed
        list.get(0).markCompleted();

        System.out.println("\nAFTER COMPLETING FIRST ITEM:");

        // Print again to see updated urgency
        for (PlanItem item : list) {
            System.out.println(item.getInfo());
        }

        // Calculate total remaining hours (only not completed items)
        int totalHours = 0;
        for (PlanItem item : list) {
            if (!item.isCompleted()) {
                totalHours += item.getHoursNeeded();
            }
        }

        System.out.println("\nTotal remaining hours: " + totalHours);

        // Find the most urgent item
        PlanItem mostUrgent = list.get(0);

        for (PlanItem item : list) {
            if (item.calculateUrgency() > mostUrgent.calculateUrgency()) {
                mostUrgent = item;
            }
        }

        System.out.println("Most urgent item:");
        System.out.println(mostUrgent.getInfo());
    }
}