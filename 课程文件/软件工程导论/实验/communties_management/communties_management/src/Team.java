import java.util.ArrayList;
import java.util.Objects;

public class Team {
    private String Id;
    private Student capital;
    private ArrayList<Student> members = new ArrayList<>();
    public Team(String Id,Student capital) {
        this.Id = Id;
        this.capital = capital;
    }

    public Team() {
    }

    public void Addmember(Student member) {
        members.add(member);
    }

    public void Removemember(Student member) {
        for(Student s:members) {
            if(s.getId().equals(member.getId())) {
                members.remove(s);
            }
        }
    }

    public Student getCapital() {
        return capital;
    }

    public ArrayList<Student> getMembers() {
        return members;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public void setCapital(Student capital) {
        this.capital = capital;
    }

    public void setMembers(ArrayList<Student> members) {
        this.members = members;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Team)) return false;
        return this.getId().equals(((Team)o).getId()) && this.getCapital().equals(((Team)o).getCapital()) && this.getMembers().equals(((Team)o).getMembers());
    }


}
