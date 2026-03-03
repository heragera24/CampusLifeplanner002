// Base class - represents any activity in the student's planner
public class PlanItem {

    // Common fields that every plan item has
    protected String title;      // name of the activity
    protected int daysLeft;      // how many days until it happens
    protected int hoursNeeded;   // how many hours are required
    protected boolean completed; // whether it is finished or not

    // Constructor - used to create a new plan item
    public PlanItem(String title, int daysLeft, int hoursNeeded) {
        this.title = title;
        this.daysLeft = daysLeft;
        this.hoursNeeded = hoursNeeded;
        this.completed = false; // by default, nothing is completed
    }

    // Mark the activity as completed
    public void markCompleted() {
        completed = true;
    }

    // Check if activity is completed
    public boolean isCompleted() {
        return completed;
    }

    // Get number of hours required
    public int getHoursNeeded() {
        return hoursNeeded;
    }

    // Simple urgency calculation (basic version)
    public int calculateUrgency() {
        // If completed, urgency becomes 0
        if (completed) {
            return 0;
        }
        // The fewer days left, the higher the urgency
        return 10 - daysLeft;
    }

    // Method to display information about the item
    public String getInfo() {
        return "Title: " + title +
                ", Days left: " + daysLeft +
                ", Hours: " + hoursNeeded +
                ", Urgency: " + calculateUrgency() +
                ", Completed: " + completed;
    }
}