public class Student extends User{
    private String grade;

    public Student() {

    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Student(String id, String name, String phoneNo, String email, String department, boolean if_remain, String grade) {
        super(id, name, phoneNo, email, department, if_remain);
        this.grade = grade;
    }
}
