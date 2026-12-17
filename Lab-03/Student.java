class Student {

    private String name;
    private double score;

    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String calculateGrade() {
        if (score >= 80) {
            return "A";
        } else if (score >= 70) {
            return "B";
        } else if (score >= 60) {
            return "C";
        } else if (score >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("-----------------");
    }
}