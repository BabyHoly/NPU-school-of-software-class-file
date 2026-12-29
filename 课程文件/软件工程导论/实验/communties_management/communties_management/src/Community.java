import java.util.ArrayList;

public class Community {
    private String name;
    private Student charger;
    private ArrayList<Teacher> guideTeachers = new ArrayList<>();
    private ArrayList<Student> members = new ArrayList<>();
    private ArrayList<Activity> activities = new ArrayList<>();
    private float communityfund = 0;
    private float rank = 0;
    private int ranknumber = 0;
    private boolean type;
    public Community(String name,Student charger,boolean type) {
        this.name = name;
        this.charger = charger;
        this.type=type;
    }

    public void Rank(float rank) {
        this.rank = (this.rank*ranknumber+rank)/(++ranknumber);
    }

    public void addFund(float money) {
        rank += money;
    }

    public void useFund(float money) {
        rank -= money;
    }

    public void addmember(Student member) {
        members.add(member);
    }

    public void removemember(Student member) {
        for(Student s:members) {
            if(s.getId().equals(member.getId())) {
                members.remove(s);
            }
        }
    }

    public void addGuideTeacher(Teacher teacher) {
        guideTeachers.add(teacher);
    }

    public void removeGuideTeacher(Teacher teacher) {
        for(Teacher t:guideTeachers) {
            if(t.getId().equals(teacher.getId())) {
                guideTeachers.remove(t);
            }
        }
    }

    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    public String getName() {
        return name;
    }

    public Student getCharger() {
        return charger;
    }

    public ArrayList<Teacher> getGuideTeachers() {
        return guideTeachers;
    }

    public ArrayList<Student> getMembers() {
        return members;
    }

    public ArrayList<Activity> getActivities() {
        return activities;
    }

    public float getCommunityfund() {
        return communityfund;
    }

    public float getRank() {
        return rank;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCharger(Student charger) {
        this.charger = charger;
    }

    public void setGuideTeachers(ArrayList<Teacher> guideTeachers) {
        this.guideTeachers = guideTeachers;
    }

    public void setMembers(ArrayList<Student> members) {
        this.members = members;
    }

    public void setActivities(ArrayList<Activity> activities) {
        this.activities = activities;
    }

    public void setCommunityfund(float communityfund) {
        this.communityfund = communityfund;
    }

    public void setRank(float rank) {
        this.rank = rank;
    }

    public void setRanknumber(int ranknumber) {
        this.ranknumber = ranknumber;
    }
}
