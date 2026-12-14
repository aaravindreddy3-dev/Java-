
public class BeanDemo {

    public static void main(String[] args) {

        StudentBean student = new StudentBean();

        student.setId(101);
        student.setName("Arun");
        student.setMarks(85.5);

        System.out.println("Student Details");

        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Marks: " + student.getMarks());
    }
}