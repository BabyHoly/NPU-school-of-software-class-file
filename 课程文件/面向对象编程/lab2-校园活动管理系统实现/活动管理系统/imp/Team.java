package imp;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName Team
 * @author 吕昊临
 * @Description 构建Team
 * @date 2023年10月20日 上午00:25:30
 * @version 1.0.0
 */

public class Team {
    private String teamid;
    private String teamName;
    private String department;
    private Student creator;
    private List<Student> students;
    private List<Teacher> teachers;

    public Team(String initteamid,String initteamname,String initdepartment,Student initcreator)
    {
        teamid=initteamid;
        teamName=initteamname;
        department=initdepartment;
        creator=initcreator;
        students=new ArrayList<Student>();
        teachers=new ArrayList<Teacher>();
    }

    public String getTeamid()
    {
        return teamid;
    }

    public String getDepartment()
    {
        return department;
    }

    public Student getcreator()
    {
        return creator;
    }

    public String toString()
    {
        return "teamid: "+teamid+"_teamName: "+teamName+"_department: "+department+"_creator: "+creator+"_students: "+students;
    }

    public List<Student> getStudentList()
    {
        return students;
    }

    public List<Teacher> getTeacherList()
    {
        return teachers;
    }

    public void addStudent(Student student)
    {
        students.add(student);
    }

    public void addTeacher(Teacher teacher)
    {
        teachers.add(teacher);
    }
}
