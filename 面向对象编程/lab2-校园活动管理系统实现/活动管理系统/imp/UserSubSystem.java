package imp;

import java.util.*;

/**
 * @ClassName UserSubStstem
 * @author 吕昊临
 * @Description 创建Class UserSubSystem
 * @date 2023年10月21日 下午10:00:05
 * @version 1.0.0
 */

public class UserSubSystem {
    public ArrayList<User> users = new ArrayList<>();

	/**
	 * @Title addStudent
	 * @Description 添加学生
	 * @param student
	 * @return void
	 */

    public void addStudent(Student student)
    {
		users.add(student);
	}

	/**
	 * @Title removeStudentById
	 * @Description 根据id，删除学生
	 * @param id
	 * @return void
	 */

    public void removeStudentById(String id)
    {
		for (int i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Student && users.get(i).getId().equals(id))
            {
				users.remove(i);
			}
		}
	}

	/**
	 * @Title getStudentById
	 * @Description 根据id，获得学生信息
	 * @param id
	 * @return Student
	 */

    public Student getStudentById(String id)
    {
        for(Student stu:getStudentList())
        {
            if(stu.getId().equals(id))
            {
                return stu;
            }
        }
        return null;
    }

	/**
	 * @Title getStudentList
	 * @Description 获得学生列表
	 * @return ArrayList<Student>
	 */

    public ArrayList<Student> getStudentList()
    {
		ArrayList<Student> ret = new ArrayList<>();
		for (int i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Student)
            {
				ret.add((Student) (users.get(i)));
			}
		}
		return ret;
	}

	/**
	 * @Title addOrganizer
	 * @Description 增加主办方
	 * @param organizer
	 * @return void
	 */

    public void addOrganizer(Organizer organizer)
    {
		users.add(organizer);
	}

	/**
	 * @Title removeOrganizerById
	 * @Description 根据id删除主办方
	 * @param id
	 * @return void
	 */

    public void removeOrganizerById(String id)
    {
		for (int i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Organizer)
            {
				users.remove(i);
			}
		}
	}

	/**
	 * @Title getOrganizerById
	 * @Description 根据id查询主办方
	 * @param id
	 * @return Organizer
	 */

    public Organizer getOrganizerById(String id)
    {
		int i;
		for (i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Organizer && users.get(i).getId().equals(id))
            {
				break;
			}
		}
		return (Organizer) users.get(i);
	}

	/**
	 * @Title getOrganizersList
	 * @Description 获得主办方列表
	 * @return ArrayList<Organizer>
	 */

    public ArrayList<Organizer> getOrganizersList()
    {
		ArrayList<Organizer> ret = new ArrayList<>();
		for (int i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Organizer)
            {
				ret.add((Organizer) (users.get(i)));
			}
		}
		return ret;
	}

	/**
	 * @Title addTeacher
	 * @Description 添加一位老师
	 * @param teacher
	 * @return void
	 */

    public void addTeacher(Teacher teacher)
    {
		users.add(teacher);
	}

	/**
	 * @Title removeTeacherById
	 * @Description 根据id，删除老师
	 * @param id
	 * @return void
	 */

    public void removeTeacherById(String id)
    {
		for (int i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Teacher && users.get(i).getId().equals(id))
            {
				users.remove(i);
			}
		}
	}

	/**
	 * @Title getTeacherById
	 * @Description 根据id，获取老师信息
	 * @param id
	 * @return Teacher
	 */

    public Teacher getTeacherById(String id)
    {
		int i;
		for (i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Teacher && users.get(i).getId().equals(id))
            {
				return (Teacher) users.get(i);
			}
		}
		return null;
	}

	/**
	 * @Title getTeacherlist
	 * @Description 获取老师的列表
	 * @return ArrayList<Teacher>
	 */

    public ArrayList<Teacher> getTeacherList()
    {
		ArrayList<Teacher> ret = new ArrayList<>();
		for (int i = 0; i < users.size(); i++)
        {
			if (users.get(i) instanceof Teacher)
            {
				ret.add((Teacher) users.get(i));
			}
		}
		return ret;
	}

	/**
	 * @Title createTeam
	 * @Description 创建一支新的队伍
	 * @param creatorId
	 * @param teamId
	 * @param teamName
	 * @param department
	 * @return void
	 */

    public void createTeam(String creatorId, String teamId, String teamName, String department)
    {
		Student creator=getStudentById(creatorId);
		if(creator!=null)
        {
			Team team =new Team(teamId, teamName, department, creator);
			creator.getTeamList().add(team);
		}
	}

	/**
	 * @Title addStudentToTeam
	 * @Description 以id判断，将学生添加到指定队伍里
	 * @param creatorId
	 * @param studentId
	 * @param teamId
	 * @return void
	 */

    public void addStudentToTeam(String creatorId, String studentId, String teamId)
    {
		Student creator = getStudentById(creatorId);
		if(creator!=null)
        {
			for(Team team:creator.getTeamList())
			{
				if(team.getTeamid().equals(teamId))
                {
					Student student=getStudentById(studentId);
					if(student!=null)
					{
						team.addStudent(student);
					}
				}
			}
		}
	}

	/**
	 * @Title addTeacherToTeam
	 * @Description 以id判断，将老师添加到指定队伍里
	 * @param creatorId
	 * @param teacherId
	 * @param teamId
	 * @return void
	 */

    public void addTeacherToTeam(String creatorId, String teacherId, String teamId)
    {
		Student creator = getStudentById(creatorId);
		if(creator!=null)
        {
			for(Team team:creator.getTeamList())
			{
				if(team.getTeamid().equals(teamId))
                {
					Teacher teacher=getTeacherById(teacherId);
					if(teacher!=null)
					{
						team.addTeacher(teacher);
					}
				}
			}
		}
	}
}
