public class Manage_person {
    private Team team;
    private Student student;

    public void addCapitalToTeam(Team team,Student student){
        team.setCapital(student);
    }
    public void addCapitalToTeam(Team team,Student Capital,Student BegetInStu,Activity activity){
        if(team.getCapital().equals(Capital)){
            if(activity.getTeamMaxnum()<=team.getMembers().size()+1){
                team.Addmember(BegetInStu);
            }
            else{
                System.out.println("人满了");
            }
        }
        else{
            System.out.println("这个人不是管理员");
        }
    }
    public void addTeamToActivity(Team team,Activity activity){
        activity.addTeam(team);
    }

}
