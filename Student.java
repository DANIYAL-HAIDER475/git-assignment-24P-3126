public class Student {
    String name;
    String rollNo;
    double[] marks;

    public Student(String name, String rollNo, double[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public double average() {
        double sum = 0;

        for (double mark : marks) {
            sum += mark;
        }

        return sum / marks.length;
    }
}
public String grade() {
    double avg = average();

<<<<<<< HEAD
    if (avg >= 90) {
=======
    if (avg >= 85) {
>>>>>>> feature-grading
        return "A";
    } else if (avg >= 80) {
        return "B";
    } else if (avg >= 70) {
        return "C";
    } else {
        return "F";
    }
}