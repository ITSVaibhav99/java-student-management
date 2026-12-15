/** Represents one student and their academic marks. */
public class Student {
    private final int id;
    private String name;
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        if (id <= 0) throw new IllegalArgumentException("ID must be a positive number.");
        this.id = id;
        setName(name);
        setCourse(course);
        setMarks(marks);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be blank.");
        this.name = name.trim();
    }

    public void setCourse(String course) {
        if (course == null || course.trim().isEmpty()) throw new IllegalArgumentException("Course cannot be blank.");
        this.course = course.trim();
    }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be between 0 and 100.");
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("%-8d %-24s %-18s %6.2f", id, name, course, marks);
    }
}

