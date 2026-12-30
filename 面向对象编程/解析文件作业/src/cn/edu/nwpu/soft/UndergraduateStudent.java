package cn.edu.nwpu.soft;

import java.util.Date;

public class UndergraduateStudent extends StudentInfo {
    private String tutor;

    public UndergraduateStudent(String studentNumber, String studentName, char gander, Date birthday, String academy,
            String major, String tutor) {
        super(studentNumber, studentName, gander, birthday, academy, major);
        this.tutor = tutor;
    }

    public String getTutor() {
        return tutor;
    }

    public void setTutor(String tutor) {
        this.tutor = tutor;
    }

    public String toString() {
        return super.toString()+"tutor:" +tutor;
    }
}
