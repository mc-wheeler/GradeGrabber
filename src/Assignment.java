public class Assignment {
    private String name;
    private double score;
    private double total;
    private double grade;

    public Assignment(String name, double score, double total) {
        this.name = name;
        this.score = score;
        this.total = total;
        this.grade = (score / total) * 100;
    }
    
    public String getName() {
    	return this.name;
    }

    public double getGrade() {
        return this.grade;
    }

    public double getScore() {
        return this.score;
    }

    public double getTotal() {
        return this.total;
    }
    
    public void setTotal(double t) {
    	this.total = t;
    	this.grade = (this.score / t) * 100;
    }

    // Updates score and recalculates grade
    public void setScore(double s) {
        this.score = s;
        this.grade = (s / this.total) * 100;
    }
}
