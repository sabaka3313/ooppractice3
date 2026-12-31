public class Student extends Person {

    private String group;
    private final GradeBook gradeBook = new GradeBook();
    private University university;
    public Student(String name, int age, String group) {
        super(name, age);
        this.group = group;
    }

    public String getGroup() {
        return group;
    }

    public GradeBook getGradeBook() {
        return gradeBook;
    }
    public void setUniversity(University university) {
        this.university = university;
    }

    public University getUniversity() {
        return university;
    }
}
