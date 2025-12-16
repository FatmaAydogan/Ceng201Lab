package SortingExercise;

public class Student {
    public int rowno;
    public int studentId;
    public String firstname;
    public String lastname;
    public String section;
    public int grade;
    public String email;

    public Student(int rowno, int studentId, String firstname, String lastname, String section, int grade, String email) {
        this.rowno = rowno;
        this.studentId = studentId;
        this.firstname = firstname;
        this.lastname = lastname;
        this.section = section;
        this.grade = grade;
        this.email = email;


    }
    public String StudentInfo() {
        return rowno + "|"+ studentId +"|"+firstname + " |" + lastname + " |" + section + " |" + grade + " |" + email;
    }




}
