package imp;

import java.util.ArrayList;

/**
 * @ClassName ActivityManagementSystem
 * @author 吕昊临
 * @Description 构建Class ActivityManagementSystem
 * @date 2023年10月19日 下午10:32:00
 * @version 1.0.0
 */

public class ActivityManagementSystem {
    private ActivitySubSystem activity;
	private UserSubSystem user;

	/** 
	 * @Title ActivityManagementSystem
	 * @Description 构造函數
	 * @param activity
	 * @param user 
	 */

    public ActivityManagementSystem()
    {
		activity = new ActivitySubSystem();
		user = new UserSubSystem();
	}

    public ActivitySubSystem getActivitySubSystem()
    {
		return activity;
	}

    public UserSubSystem getUserSubSystem()
    {
		return user;
	}

	/**
	 * @Title displayUserSubSystem
	 * @Description 查看用户信息
	 * @return void
	 */

    public void displayUserSubSystem()
    {
		ArrayList<Student> students = user.getStudentList();
		for (int i = 0; i < students.size(); i++)
        {
			System.out.println(students.get(i).toString());
		}
		ArrayList<Teacher> teachers = user.getTeacherList();
		for (int i = 0; i < teachers.size(); i++)
        {
			System.out.println(teachers.get(i).toString());
		}
		ArrayList<Organizer> organizers = user.getOrganizersList();
		for (int i = 0; i < organizers.size(); i++)
        {
			System.out.println(organizers.get(i).toString());
		}
	}

	/**
	 * @Title displayActivitySubSystem
	 * @Description 查看活动信息
	 * @return void
	 */
    
    public void displayActivitySubSystem()
    {
		for (int i = 0; i < activity.getActivityList().size(); i++)
        {
			Activity act = activity.getActivityList().get(i);
			System.out.println(act.toString());
		}
	}
}
