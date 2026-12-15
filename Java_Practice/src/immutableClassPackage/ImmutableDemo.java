package immutableClassPackage;

public class ImmutableDemo {
    public static void main(String[] args) {
        College college = new College("IIT G", "Assam");

        Student s1 = new Student("Adarsh", 22, college);
        System.out.println(s1.getCollege().name);
        s1.getCollege().name = "IIT B";
        System.out.println(s1.getCollege().name);
    }
}

//Immuatble Class
final class Student {
    private final String name;
    private final int age;
    private final College college;

    public Student(String name, int age, College college) {
        this.name = name;
        this.age = age;
        //this.college = college; // Shallow Copy
        this.college = new College(college.name, college.address); //Defensive Copy
    }

    //getters
    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public College getCollege() {
        //return this.college; // Shallow Copy and leads to mutability
        return new College(this.college.name, this.college.address); // Defensive Copy
    }

}

class College{
    String name;
    String address;

    College(String name, String address) {
        this.name = name;
        this.address = address;
    }

    //getters
}
