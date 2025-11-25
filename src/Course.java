import java.util.LinkedList;

public class Course {

    private String name;
    private GradingScale scale;
    private boolean rounding;
    private LinkedList<Category> categories;

    public Course(String name, boolean rounding, GradingScale scale) {
        this.name = name;
        this.rounding = rounding;
        this.categories = new LinkedList<Category>();
        this.scale = scale != null ? scale : new GradingScale(true); // Default to basic scale if null
    }

    public String getName() {
        return this.name;
    }

    public LinkedList<Category> getCategories() {
        return this.categories;
    }

    // Add a category to the course
    public void addCategory(Category category) {
        this.categories.add(category);
    }

    // Calculate the final grade for the course
    public double getFinalGrade() {
        double weightedGrade = 0;
        double totalWeight = 0;
        for (Category category : categories) {
            double categoryGrade = category.getCategoryGrade();
            weightedGrade += categoryGrade * (category.getWeight() / 100.0);
            totalWeight += category.getWeight();
        }

        //round final grade
        return rounding ? Math.round(weightedGrade) : weightedGrade;
    }

    public String getLetterGrade(double grade) {
        return scale.grading(grade);
    }
}
