import java.util.Scanner;
import java.util.HashMap;
import java.util.LinkedList;

public class Menu {

    private static Scanner scanner = new Scanner(System.in);
    private static CourseList courseList = new CourseList();

    public static void main(String[] args) {
        // Main menu loop
        while (true) {
            System.out.println("\n===== Grade Grabber Menu =====");
            System.out.println("1. Add a new course");
            System.out.println("2. Edit an existing course");
            System.out.println("3. View all courses");
            System.out.println("4. Exit");
            System.out.print("Please select an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    editCourse();
                    break;
                case 3:
                    viewCourses();
                    break;
                case 4:
                    System.out.println("Exiting program.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Method to add a new course
    private static void addCourse() {
        System.out.print("Enter the course name: ");
        String courseName = scanner.nextLine();
        System.out.print("Enable rounding for final grade (true/false): ");
        boolean rounding = scanner.nextBoolean();
        scanner.nextLine();  
        System.out.print("Would you like to use the basic grading scale? (yes/no): ");
        String useBasicScale = scanner.nextLine();

        GradingScale gradingScale = null;
        if (useBasicScale.equalsIgnoreCase("yes")) {
            gradingScale = new GradingScale(true); 
        } else {
            gradingScale = createCustomGradingScale();
        }

        Course course = new Course(courseName, rounding, gradingScale);
        courseList.addCourse(course);
        System.out.println("Course added: " + courseName);
    }

    // Method to create a custom grading scale
    private static GradingScale createCustomGradingScale() {
        HashMap<String, Double> customScale = new HashMap<String, Double>();
        System.out.println("Enter the custom grading thresholds:");
        System.out.println("For each grade (e.g., 'A', 'B+', 'C-', etc.), enter the minimum percentage for that grade.");
        System.out.println("Enter 'done' when you are finished.");

        while (true) {
            System.out.print("Enter grade (e.g., A, B+, etc.) or 'done': ");
            String grade = scanner.nextLine();

            if (grade.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter the percentage threshold for grade " + grade + ": ");
            double threshold = scanner.nextDouble();
            scanner.nextLine();  // Consume newline

            customScale.put(grade, threshold);
        }

        GradingScale gradingScale = new GradingScale(false); // Custom grading scale
        gradingScale.setCustomScale(customScale);  // Set the custom scale
        return gradingScale;
    }

    // Method to view all courses
    private static void viewCourses() {
        LinkedList<Course> courses = courseList.getCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            System.out.println("List of courses:");
            for (Course course : courses) {
                System.out.println("- " + course.getName());
            }
        }
    }

    // Method to edit an existing course
    private static void editCourse() {
        System.out.print("Enter the name of the course you want to edit: ");
        String courseName = scanner.nextLine();
        Course course = findCourseByName(courseName);

        if (course != null) {
            courseMenu(course);
        } else {
            System.out.println("Course not found.");
        }
    }

    // Method to find a course by name
    private static Course findCourseByName(String courseName) {
        for (Course course : courseList.getCourses()) {
            if (course.getName().equalsIgnoreCase(courseName)) {
                return course;
            }
        }
        return null;
    }

    // Method for the course menu where users can edit the course
    private static void courseMenu(Course course) {
        while (true) {
            System.out.println("\n===== Editing Course: " + course.getName() + " =====");
            System.out.println("1. View categories and assignments");
            System.out.println("2. Add a new category");
            System.out.println("3. Add a new assignment to a category");
            System.out.println("4. Edit an existing category");
            System.out.println("5. Edit an existing assignment");
            System.out.println("6. Calculate final grade for this course");
            System.out.println("7. Return to main menu");
            System.out.print("Please select an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    viewCategoriesAndAssignments(course);
                    break;
                case 2:
                    addCategoryToCourse(course);
                    break;
                case 3:
                    addAssignmentToCategory(course);
                    break;
                case 4:
                    editCategory(course);
                    break;
                case 5:
                    editAssignment(course);
                    break;
                case 6:
                    calculateFinalGrade(course);
                    break;
                case 7:
                    return; 
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    //views categories and assignments for a course
    private static void viewCategoriesAndAssignments(Course course) {
        LinkedList<Category> categories = course.getCategories();
        if (categories.isEmpty()) {
            System.out.println("No categories available.");
        } else {
            System.out.println("\nCategories and Assignments for " + course.getName() + ":");
            for (Category category : categories) {
                System.out.println("Category: " + category.getName() + " (Weight: " + category.getWeight() + "%)");
                for (Assignment assignment : category.getAssignments()) {
                    System.out.println("- " + assignment.getName() + " (Score: " + assignment.getScore() + "/" + assignment.getTotal() + ")");
                }
            }
        }
    }

    // adds a category to a course
    private static void addCategoryToCourse(Course course) {
        System.out.print("Enter the category name: ");
        String categoryName = scanner.nextLine();
        System.out.print("Enter the weight for this category (as a percentage): ");
        int categoryWeight = scanner.nextInt();
        scanner.nextLine(); 

        Category category = new Category(categoryName, categoryWeight);
        course.addCategory(category);
        System.out.println("Category added: " + categoryName);
    }

    //adds an assignment to a category
    private static void addAssignmentToCategory(Course course) {
        System.out.print("Enter the category name to add an assignment: ");
        String categoryName = scanner.nextLine();
        Category category = findCategoryByName(course, categoryName);

        if (category != null) {
            System.out.print("Enter the assignment name: ");
            String assignmentName = scanner.nextLine();
            System.out.print("Enter the score for this assignment: ");
            double score = scanner.nextDouble();
            System.out.print("Enter the total points for this assignment: ");
            double total = scanner.nextDouble();
            scanner.nextLine();  // Consume newline

            Assignment assignment = new Assignment(assignmentName, score, total);
            category.addAssignment(assignment);
            System.out.println("Assignment added to " + categoryName + ": " + assignmentName);
        } else {
            System.out.println("Category not found.");
        }
    }

    //finds a category by name within a course
    private static Category findCategoryByName(Course course, String categoryName) {
        for (Category category : course.getCategories()) {
            if (category.getName().equalsIgnoreCase(categoryName)) {
                return category;
            }
        }
        return null;
    }

    // edits a category
    private static void editCategory(Course course) {
        System.out.print("Enter the category name you want to edit: ");
        String categoryName = scanner.nextLine();
        Category category = findCategoryByName(course, categoryName);

        if (category != null) {
            System.out.print("Enter the new name for this category: ");
            String newCategoryName = scanner.nextLine();
            System.out.print("Enter the new weight for this category: ");
            int newCategoryWeight = scanner.nextInt();
            scanner.nextLine(); 

            category.setName(newCategoryName);
            category.setWeight(newCategoryWeight);
            System.out.println("Category updated: " + categoryName);
        } else {
            System.out.println("Category not found.");
        }
    }

    //edits an assignment in a category
    private static void editAssignment(Course course) {
        System.out.print("Enter the category name to edit an assignment: ");
        String categoryName = scanner.nextLine();
        Category category = findCategoryByName(course, categoryName);

        if (category != null) {
            System.out.print("Enter the assignment name you want to edit: ");
            String assignmentName = scanner.nextLine();
            Assignment assignment = findAssignmentByName(category, assignmentName);

            if (assignment != null) {
                System.out.print("Enter the new score for this assignment: ");
                double newScore = scanner.nextDouble();
                System.out.print("Enter the new total points for this assignment: ");
                double newTotal = scanner.nextDouble();
                scanner.nextLine();

                assignment.setScore(newScore);
                assignment.setTotal(newTotal);
                System.out.println("Assignment updated: " + assignmentName);
            } else {
                System.out.println("Assignment not found.");
            }
        } else {
            System.out.println("Category not found.");
        }
    }

    //finds an assignment by name within a category
    private static Assignment findAssignmentByName(Category category, String assignmentName) {
        for (Assignment assignment : category.getAssignments()) {
            if (assignment.getName().equalsIgnoreCase(assignmentName)) {
                return assignment;
            }
        }
        return null;
    }

    //calculates final grade for a course
    private static void calculateFinalGrade(Course course) {
        double finalGrade = course.getFinalGrade();
        System.out.println("Final grade for " + course.getName() + ": " + finalGrade);
    }
}
