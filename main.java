import java.util.ArrayList;
import java.util.Scanner;

//  COURSE CLASS 
class Course {
    private String courseName;
    private String courseCode;

    public Course(String name, String code) {
        this.courseName = name;
        this.courseCode = code;
    }

    public String getName() {
        return courseName;
    }

    public String getCode() {
        return courseCode;
    }

    @Override
    public String toString() {
        return courseName + " (" + courseCode + ")";
    }
}

//  TASK CLASS 
class Task {
    private String title;
    private String dueDate;
    private String status;

    public Task(String title, String dueDate) {
        this.title = title;
        this.dueDate = dueDate;
        this.status = "Pending";
    }

    public void markCompleted() {
        this.status = "Completed";
    }

    @Override
    public String toString() {
        return title + " | Due: " + dueDate + " | Status: " + status;
    }
}

//  PERFORMANCE CLASS 
class Performance {
    private int totalMarks = 0;
    private int maxMarks = 0;

    public void addMarks(int score, int outOf) {
        totalMarks += score;
        maxMarks += outOf;
    }

    public double getPercentage() {
        if (maxMarks == 0) return 0;
        return (totalMarks * 100.0) / maxMarks;
    }

    @Override
    public String toString() {
        return "Total: " + totalMarks + "/" + maxMarks +
               " | Percentage: " + String.format("%.2f", getPercentage()) + "%";
    }
}

//  STUDY PLANNER CLASS 
class StudyPlanner {
    ArrayList<Course> courses = new ArrayList<>();
    ArrayList<Task> tasks = new ArrayList<>();
    Performance performance = new Performance();

    public void addCourse(String name, String code) {
        courses.add(new Course(name, code));
        System.out.println("Course added successfully!");
    }

    public void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses added yet.");
            return;
        }
        System.out.println("Courses:");
        for (Course c : courses) {
            System.out.println("- " + c);
        }
    }

    public void addTask(String title, String dueDate) {
        tasks.add(new Task(title, dueDate));
        System.out.println("Task added!");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks added yet.");
            return;
        }
        System.out.println("Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public void completeTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Invalid task number!");
            return;
        }
        tasks.get(index).markCompleted();
        System.out.println("Task marked as completed.");
    }

    public void addMarks(int score, int outOf) {
        performance.addMarks(score, outOf);
        System.out.println("Marks added.");
    }

    public void viewPerformance() {
        System.out.println(performance);
    }
}

// MAIN CLASS 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudyPlanner planner = new StudyPlanner();

        while (true) {
            System.out.println("\n===== VITyarthi Study Planner =====");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Add Task");
            System.out.println("4. View Tasks");
            System.out.println("5. Mark Task Completed");
            System.out.println("6. Add Marks");
            System.out.println("7. View Performance");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear input buffer

            switch (choice) {
                case 1:
                    System.out.print("Course Name: ");
                    String name = sc.nextLine();
                    System.out.print("Course Code: ");
                    String code = sc.nextLine();
                    planner.addCourse(name, code);
                    break;

                case 2:
                    planner.viewCourses();
                    break;

                case 3:
                    System.out.print("Task Title: ");
                    String title = sc.nextLine();
                    System.out.print("Due Date: ");
                    String due = sc.nextLine();
                    planner.addTask(title, due);
                    break;

                case 4:
                    planner.viewTasks();
                    break;

                case 5:
                    System.out.print("Enter Task Number: ");
                    int index = sc.nextInt() - 1;
                    planner.completeTask(index);
                    break;

                case 6:
                    System.out.print("Score: ");
                    int score = sc.nextInt();
                    System.out.print("Out of: ");
                    int outOf = sc.nextInt();
                    planner.addMarks(score, outOf);
                    break;

                case 7:
                    planner.viewPerformance();
                    break;

                case 8:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
