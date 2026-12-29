package imp;

/**
 * @ClassName Teacher
 * @author 吕昊临
 * @Description 构建Teacher
 * @date 2023年10月20日 上午00:21:19
 * @version 1.0.0
 */

public class Teacher extends User {
    private String teacherNo;
    private String department;

    public Teacher(String initid,String initname,String initphoneNo,String initemail,String initteacherNo,String initdepartment)
    {
        super(initid,initname,initphoneNo,initemail);
        teacherNo=initteacherNo;
        department=initdepartment;
    }

    public String getTeacherNo()
    {
        return teacherNo;
    }

    public String getDepartment()
    {
        return department;
    }

    public void setDepartment(String newdepartment)
    {
        department=newdepartment;
    }

    public String toString()
    {
        return super.toString()+"_teacherNo: "+teacherNo+"_department: "+department;
    }
}
