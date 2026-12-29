import java.util.ArrayList;

public class Activity {
    private String name;
    private ArrayList<Team> teams =new ArrayList<>();
    private ArrayList<Student> chargeStudents = new ArrayList<>();
    private ArrayList<Teacher> chargeTeachers = new ArrayList<>();
    private int teamMaxnum;
    private float rank = 0;
    private int ranknumber = 0;

    public Activity() {
    }

    public Activity(String name, int teamMaxnum) {
        this.name = name;
        this.teamMaxnum = teamMaxnum;
    }

    public void Rank(float rank) {
        this.rank = (this.rank*ranknumber+rank)/(++ranknumber);
    }

    public void addChargeTeacher(Teacher teacher) {
        chargeTeachers.add(teacher);
    }

    public void removeChargeTeacher(Teacher teacher) {
        for(Teacher t:chargeTeachers) {
            if(t.getId().equals(teacher.getId())) {
                chargeTeachers.remove(t);
            }
        }
    }

    public void addChargeStudent(Student student) {
        chargeStudents.add(student);
    }

    public void removeChargeStudent(Student student) {
        for(Student s:chargeStudents) {
            if(s.getId().equals(student.getId())) {
                chargeStudents.remove(s);
            }
        }
    }

    public void addTeam(Team team) {
        teams.add(team);
    }

    public void removeTeam(Team team) {
        for(Team at:teams) {
            if(at.getId().equals(team.getId())) {
                teams.remove(at);
            }
        }
    }

    public String getName() {
        return name;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public ArrayList<Student> getChargeStudents() {
        return chargeStudents;
    }

    public ArrayList<Teacher> getChargeTeachers() {
        return chargeTeachers;
    }

    public float getRank() {
        return rank;
    }

    public int getTeamMaxnum() {
        return teamMaxnum;
    }

    public void show() {
        System.out.println("活动名:"+name+"\n活动组织成员:");
        for(Student s:chargeStudents) {
            System.out.println(s.getName());
        }
        System.out.println("活动管理老师：");
        for(Teacher t:chargeTeachers) {
            System.out.println(t.getName());
        }
    }
    public Activity getActivity(String name){
        if(this.getName().equals(name)){
            return this;
        }
        else{
            System.out.println("输入名字错误");
            return null;
        }
    }
}
