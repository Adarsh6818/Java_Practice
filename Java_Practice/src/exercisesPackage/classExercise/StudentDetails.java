package exercisesPackage.classExercise;

public class StudentDetails{
    public static void main(String[] args) {
        // Creating object:
        Student s1 = new Student(101, "Avinash", 78.8 );
        Student s2 = new Student(102, "Stacy", 92);
        Student s3 = new Student(103, "Krishna", 88);

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();

        Student[] students = {s3 , s2, s1};
        System.out.println(s2.compareMarks(s3));
        Student.findTopper(students);

//        s1.getGrade(s1.getMarks());
    }
}

class Student {

    // Reference Variables
    private final int studentId;
    private String studentName;
    private double marks;

    // Enums
    private enum Grades {
        A ,B ,C ,D ,F;
    }

    // Constructor - parameterised
    public Student(int studentId, String studentName, double marks) {

        if ( studentId <= 0) {
            throw new IllegalArgumentException("Invalid Student ID");
        }

        if ( studentName == null || studentName.isBlank()) {
            throw new IllegalArgumentException("Invalid Student Name.");
        }

        if ( !Double.isFinite(marks) || marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks should be between 0 and 100");
        }

        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    // getter Methods
    public int getStudentId() {
        return this.studentId;
    }

    public String getStudentName() {
        return this.studentName;
    }

    public double getMarks() {
        return this.marks;
    }

    // Setter methods
    public void setStudentName (String studentName) {

        if ( studentName == null || studentName.isBlank()) {
            throw new IllegalArgumentException("Invalid Student Name.");
        }

        this.studentName = studentName;
    }

    public void setMarks (double marks) {
        if ( !Double.isFinite(marks) || marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks should be between 0 and 100");
        }
        this.marks = marks;
    }

    public void displayDetails() {
        System.out.println("\nStudent Details");
        System.out.println("-----------------------------");

        System.out.printf("Student ID   : %d%n", studentId);
        System.out.printf("Student Name : %s%n", studentName);
        System.out.printf("Marks Scored : %.2f%n", marks);
        System.out.printf("Result       : %s%n",
                isPassed() ? "PASS" : "FAIL");
        System.out.printf("Grades       : %s%n", getGrade());

        System.out.println("-----------------------------");
    }

    public boolean isPassed () {
       return this.marks >= 40;
    }

    public Grades getGrade() {

       if(this.marks >= 90 ) {
            return Grades.A;
       }
       if(this.marks >= 75 ) {
            return Grades.B;
       }
       if(this.marks >= 60 ) {
            return Grades.C;
        }
       if(this.marks >= 40 ) {
            return Grades.D;
        }
       return Grades.F;

}

 // Challenge 2: Student Comparison - Create a method that accepts another student object and determine which student scored higher

    public String compareMarks(Student otherStudent) {

        // Null value exception handling
        if (otherStudent == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        int result = Double.compare(this.marks, otherStudent.getMarks());

        //double otherMarks = otherStudent.getMarks();

        if (result == 0) {
            return "Both students have the same performance";
        } else if (result < 0) {
            return otherStudent.getStudentName() + " has scored better";
        }

        return this.getStudentName() + " has scored better";

    }

    public static Student findTopper(Student[] students) {
        if (students == null || students.length == 0){
            throw new IllegalArgumentException("No students available");
        }

        for(Student s : students) {
            if(s == null) {
                throw new IllegalArgumentException("Array elements cannot be null");
            }
        }
        int topperIndex = 0;
        for(int i = 1; i < students.length; i++){
            if(students[topperIndex].getMarks() < students[i].getMarks()) {
                topperIndex = i;
            }
        }


        System.out.println(students[topperIndex].getStudentName() + " has topped the class");
        return students[topperIndex];
    }

    public static Student findSecondTopper(Student[] students) {

        if (students == null || students.length == 0){
            throw new IllegalArgumentException("No students available");
        }

        for(Student s : students) {
            if(s == null) {
                throw new IllegalArgumentException("Array elements cannot be null");
            }
        }

        Student topper = findTopper(students);

        for(int i = 0; i < students.length ; i++) {

        }
        return students[0];
    }
}
