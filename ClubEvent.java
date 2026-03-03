// ClubEvent also extends PlanItem
public class ClubEvent extends PlanItem {

    public ClubEvent(String title, int daysLeft, int hoursNeeded) {
        super(title, daysLeft, hoursNeeded);
    }

    // Club events are usually less urgent
    @Override
    public int calculateUrgency() {
        if (completed) {
            return 0;
        }
        return 3 - daysLeft; // lower urgency formula
    }

    @Override
    public String getInfo() {
        return "Club Event -> " + super.getInfo();
    }
}