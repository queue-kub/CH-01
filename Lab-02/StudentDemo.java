public class StudentDemo {

    public static void main(String[] args) {
        Student student = new Student();

        student.name = "Alice";
        student.score = 85;

        Student student2 = new Student();
        student2.name = "Kew";
        student2.score = 100;

        Student student3 = new Student();
        student3.name = "mello";
        student3.score = 50;

        student.displayInfo();
        student2.displayInfo();
        student3.displayInfo();

        // String grade = student.calculateGrade();
        // String grade2 = student2.calculateGrade();
        // String grade3 = student3.calculateGrade();
        // System.out.println(student.name + ": " + grade);
        // System.out.println(student2.name + ": " + grade2);
        // System.out.println(student3.name + ": " + grade3);
        // System.out.println(student.name + ": " + student.calculateGrade());
        // System.out.println(student2.name + ": " + student2.calculateGrade());
        // System.out.println(student3.name + ": " + student3.calculateGrade());
    }
}