package imp;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/**
 * @ClassName ActivitySubSystem
 * @author 吕昊临
 * @Description 构建Class ActivitySubSystem
 * @date 2023年10月19日 下午10:55:57
 * @version 1.0.0
 */

public class ActivitySubSystem {
    public ArrayList<Activity> activities = new ArrayList<Activity>();

	/**
	 * @Title addActivity
	 * @Description 添加活动
	 * @param activity
	 * @return void
	 */

    public void addActivity(Activity activity)
    {
		activities.add(activity);
	}

	/**
	 * @Title removeActivityById
	 * @Description 根据ID，删除活动
	 * @param id
	 * @return void
	 */

    public void removeActivityById(String id)
    {
		for (int i = 0; i < activities.size(); i++)
        {
			if (activities.get(i).getId().equals(id))
            {
				activities.remove(i);
				break;
			}
		}
	}

	/**
	 * @Title getActivityById
	 * @Description
	 * @param id
	 * @return Activity
	 */

    public Activity getActivityById(String id)
    {
		int i = 0;
		for (; i < activities.size(); i++)
        {
			if (activities.get(i).getId().equals(id))
            {
				return activities.get(i);
			}
		}
		return null;
	}

	/**
	 * @Title getActivityByDate
	 * @Description 根据时间筛选活动
	 * @param date
	 * @return ArrayList<Activity>
	 */

    public ArrayList<Activity> getActivitiesByDate(Date date)
    {
		ArrayList<Activity> ret = new ArrayList<>();
		for (int i = 0; i < activities.size(); i++)
        {
			if (activities.get(i).getStartTime().before(date) && activities.get(i).getEndTime().after(date))
            {
				ret.add(activities.get(i));
			}
		}
		return ret;
	}

	/**
	 * @Title getActivityList
	 * @Description 得到活动列表
	 * @return ArrayList<Activity>
	 */

    public ArrayList<Activity> getActivityList()
    {
		return activities;
	}

	/**
	 * @Title checkActivityNumOfTeam
	 * @Description 查看队伍参加了几个活动
	 * @param teamId
	 * @return int
	 */

    public int checkActivityNumOfTeam(String teamId)
    {
		int i, number = 0;
		for (i = 0; i < activities.size(); i++)
        {
			Iterator<Team> teamIterator = activities.get(i).getTeamsIterator();
			while (teamIterator.hasNext())
            {
				if (teamIterator.next().getTeamid().equals(teamId))
                {
					number += 1;
					break;
				}
			}
		}
		return number;
	}
}
