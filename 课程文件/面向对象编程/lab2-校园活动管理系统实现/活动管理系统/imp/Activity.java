package imp;

import java.util.*;

/**
 * @ClassName Activity
 * @author 吕昊临
 * @Description 构建Class Activity
 * @date 2023年10月19日 下午10:33:23
 * @version 1.0.0
 */

public class Activity {
    private String id;
    private String name;
    private Date startTime;
    private Date endTime;
    private String description;
    private String site;
    private ArrayList<Team> teams=new ArrayList<Team>();
    private ArrayList<Teacher> teachers=new ArrayList<Teacher>();
    private ArrayList<Organizer> organizers=new ArrayList<Organizer>();
    
    public Activity(String initid,String initname,Date initstartTime,Date initendTime,String initdescription,String initsite)
    {
        id=initid;
        name=initname;
        startTime=initstartTime;
        endTime=initendTime;
        description=initdescription;
        site=initsite;
    }

    public String getId()
    {
        return id;
    }

    public String getname()
    {
        return name;
    }

    public Date getStartTime()
    {
        return startTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public String getDescription()
    {
        return description;
    }

    public String getSite()
    {
        return site;
    }

    public void setDescription(String newdestription)
    {
        description=newdestription;
    }

    /** 
	 * @Title Activity
	 * @Description 增加团队
	 * @param teams 
	 */

    public void addTeamToActivity(Team team)
    {
        teams.add(team);
    }

    /** 
	 * @Title Activity
	 * @Description 移除团队
	 * @param teams 
	 */

    public void removeTeamFromActivity(String id)
    {
        int j;
        for(j=0;j<teams.size();j++)
        {
            Team t=teams.get(j);
            if(t.getTeamid()==id)
            {
                teams.remove(t);
            }
        }
    }

    /** 
	 * @Title Activity
	 * @Description 增加老师
	 * @param teachers
	 */

    public void addTeacherToActivity(Teacher teacher)
    {
        teachers.add(teacher);
    }

    /** 
	 * @Title Activity
	 * @Description 移除老师
	 * @param teachers
	 */

    public void removeTeacherFromActivity(String id)
    {
        int j;
        for(j=0;j<teachers.size();j++)
        {
            Teacher t=teachers.get(j);
            if(t.getId()==id)
            {
                teachers.remove(t);
            }
        }
    }

    /** 
	 * @Title Activity
	 * @Description 增加主办方
	 * @param organizers
	 */

    public void addOrganizerToActivity(Organizer organizer)
    {
        organizers.add(organizer);
    }

    public void removeOrganizerFromActivity(String id)
    {
        int j;
        for(j=0;j<organizers.size();j++)
        {
            Organizer t=organizers.get(j);
            if(t.getId()==id)
            {
                organizers.remove(t);
            }
        }
    }

    /** 
	 * @Title Activity
	 * @Description 移除主办方
	 * @param organizers
	 */

    public String toString()
    {
        return "id: "+id+"_name: "+name+"_startTime: "+startTime+"_endTime: "+endTime+"_description: "+description+"_site: "+site;
    }

    /** 
	 * @Title Activity
	 * @Description 比较
	 * @param id
	 */

    public boolean equals(Object o)
    {
        if(o instanceof Activity)
        {
            Activity e=(Activity)o;
            return this.id==e.id;
        }
        else
        {
            return false;
        }
    }

    public Iterator<Team> getTeamsIterator()
    {
        return this.teams.iterator();
    }

    public Iterator<Teacher> getTeachersIterator()
    {
        return this.teachers.iterator();
    }

    public Iterator<Organizer> getOrganizersIterator()
    {
        return this.organizers.iterator();
    }
}
