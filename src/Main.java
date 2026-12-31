public class Main {
    public static void main(String[] args) {

        Student student = new Student("Sabina", 19, "SE-2606");

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Group: " + student.getGroup());

        student.getGradeBook().setGrade(80);
        System.out.println("Grade: " + student.getGradeBook().getGrade());

        University university = new University("AITU");
        student.setUniversity(university);

        System.out.println("University: " + student.getUniversity().getName());
    }
}
