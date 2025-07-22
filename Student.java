import java.util.*;

public class Student {
    private String name;
    private String group;
    private int course;
    private Map<String, Integer> grades;

    public Student(String name, String group, int course, Map<String, Integer> grades) {
        for (Integer grade : grades.values()) {
            if (grade <= 0) {
                throw new RuntimeException();
            }
        }

        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public double getAverageGrade() {

        if (grades.size() <= 1) {
            return 0.0;
        }

        int sum = 0;
        for (Integer o : grades.values()) {
            sum += o;
        }
        return (double) sum / grades.size();

    }

    public void transferNextCourse() {
        if (getAverageGrade() >= 3.0) {
            course++;
        }
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public static void deleteStudent(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAverageGrade() < 3.0) {
                iterator.remove();
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса: ");
        for (Student s : students) {
            if (s.getCourse() == course) {
                System.out.println(s.getName());
            }
        }
    }

    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Иван Петров", "БИ203", 2,
                Map.of("Математика", 9, "Физика", 8, "Биология", 7)));
        students.add(new Student("Мария Кириллова", "Э98", 2,
                Map.of("Английский", 3, "История", 2)));
        students.add(new Student("Ксения Петрова", "Б56", 2,
                Map.of("Математика", 9, "Психология", 9)));
        for (Student s : students) {
            s.transferNextCourse();
        }
        deleteStudent(students);
        printStudents(students, 3);
    }
}