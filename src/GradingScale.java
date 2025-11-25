import java.util.Map;
import java.util.HashMap;

public class GradingScale {

    private boolean basic;  
    private HashMap<String, Double> gradeThresholds;

    // Constructor for Basic Scale
    public GradingScale(boolean basic) {
        this.basic = basic;
        this.gradeThresholds = new HashMap<>();
        if (basic) {
            // Set the default basic grading scale
            setDefaultBasicScale();
        }
    }

    // Set default grading thresholds for basic scale
    private void setDefaultBasicScale() {
        gradeThresholds.put("A", 93.0);
        gradeThresholds.put("A-", 90.0);
        gradeThresholds.put("B+", 87.0);
        gradeThresholds.put("B", 83.0);
        gradeThresholds.put("B-", 80.0);
        gradeThresholds.put("C+", 77.0);
        gradeThresholds.put("C", 73.0);
        gradeThresholds.put("C-", 70.0);
        gradeThresholds.put("D+", 67.0);
        gradeThresholds.put("D", 63.0);
        gradeThresholds.put("D-", 60.0);
        gradeThresholds.put("F", 0.0);
    }

    // Method to set a custom grading scale
    public void setCustomScale(HashMap<String, Double> customScale) {
        this.gradeThresholds = customScale;
    }

    // Method to get the letter grade based on a percentage
    public String grading(double grade) {
        for (Map.Entry<String, Double> entry : gradeThresholds.entrySet()) {
            if (grade >= entry.getValue()) {
                return entry.getKey();
            }
        }
        return "F";
    }
}
