// ExamPreparation also inherits from PlanItem
public class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, int daysLeft, int hoursNeeded) {
        super(title, daysLeft, hoursNeeded);
    }

    // Exams are more important, so urgency is higher
    @Override
    public int calculateUrgency() {
        if (completed) {
            return 0;
        }
        return hoursNeeded * 2 - daysLeft;
    }

    @Override
    public String getInfo() {
        return "Exam -> " + super.getInfo();
    }
}