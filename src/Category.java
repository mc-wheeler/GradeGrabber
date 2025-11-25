import java.util.LinkedList;

public class Category {
    private String name;
    private int weight;
    private LinkedList<Assignment> assignments;

    public Category(String name, int weight) {
        this.name = name;
        this.weight = weight;
        this.assignments = new LinkedList<Assignment>();
    }

    public String getName() {
        return this.name;
    }
    
    public void setName(String n) {
    	this.name = n;
    }

    public int getWeight() {
        return this.weight;
    }
    
    public void setWeight(int w) {
    	this.weight = w;
    }

    public LinkedList<Assignment> getAssignments() {
        return this.assignments;
    }

    // Adds an assignment to this category
    public void addAssignment(Assignment assignment) {
        this.assignments.add(assignment);
    }

    // Removes an assignment from this category
    public void deleteAssignment(Assignment assignment) {
        this.assignments.remove(assignment);
    }

    // Calculates the average grade for the category
    public double getCategoryGrade() {
        double totalScore = 0;
        double totalPossible = 0;
        for (Assignment assignment : assignments) {
            totalScore += assignment.getScore();
            totalPossible += assignment.getTotal();
        }
        return (totalScore / totalPossible) * 100;
    }
}

