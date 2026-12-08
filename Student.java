public class Student {

    // ---------- Fields ----------
    private int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    // Shared by all students: how many Student objects were created
    private static int studentCount = 0;

    // ---------- Constructor ----------
    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount = studentCount + 1;
    }

    // ---------- Getters ----------
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    // ---------- Setters (grade must be from 0 to 100) ----------
    public void setName(String name) {
        this.name = name;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade >= 0 && mathGrade <= 100) {
            this.mathGrade = mathGrade;
        } else {
            System.out.println("Invalid math grade. It must be from 0 to 100.");
        }
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade >= 0 && scienceGrade <= 100) {
            this.scienceGrade = scienceGrade;
        } else {
            System.out.println("Invalid science grade. It must be from 0 to 100.");
        }
    }

    // ---------- Other methods ----------

    // Average of the two grades
    public double getAverage() {
        double average = (mathGrade + scienceGrade) / 2;
        return average;
    }

    // "Pass" if the average is 60 or more, otherwise "Fail"
    public String getStatus() {
        if (getAverage() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    // Prints all the student's information
    public void displayInfo() {
        System.out.println("ID: " + id
                + " | Name: " + name
                + " | Math: " + mathGrade
                + " | Science: " + scienceGrade
                + " | Average: " + getAverage()
                + " | Status: " + getStatus());
    }
}
