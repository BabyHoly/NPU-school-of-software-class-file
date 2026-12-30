package imp;

import java.util.ArrayList;

/**
 * @ClassName Student
 * @author 吕昊临
 * @Description 构建Student
 * @date 2023年10月19日 下午11:50:11
 * @version 1.0.0
 */

public class Student extends User {
    private String studentNo;
    private boolean gender;
    private String grade;
    private String department;
    private ArrayList<Team> teams=new ArrayList<Team>();

    public Student(String initid,String initname,String initphoneNo,String initemail,String initstudentNo,boolean initgender,String initgrade,String initdepartment)
    {
        super(initid,initname,initphoneNo,initemail);
        studentNo=initstudentNo;
        gender=initgender;
        grade=initgrade;
        department=initdepartment;
    }

    public String getStudentNo()
    {
        return studentNo;
    }

    public boolean getGender()
    {
        return gender;
    }

    public String getGrade()
    {
        return grade;
    }

    public String getDepartment()
    {
        return department;
    }

    public ArrayList<Team> getTeamList()
    {
        return teams;
    }

    public String toString()
    {
        return super.toString()+"_ studentNo: "+studentNo+"_gender: "+gender+"_grade: "+grade+"_department: "+department;
    }
}
