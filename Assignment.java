// Assignment class inherits from PlanItem
public class Assignment extends PlanItem {

    // Constructor calls the parent constructor
    public Assignment(String title, int daysLeft, int hoursNeeded) {
        super(title, daysLeft, hoursNeeded);
    }

    // Override urgency calculation for assignments
    @Override
    public int calculateUrgency() {
        if (completed) {
            return 0;
        }
        // Assignments depend on both hours needed and days left
        return hoursNeeded + (5 - daysLeft);
    }

    // Override display method
    @Override
    public String getInfo() {
        return "Assignment -> " + super.getInfo();
    }
}