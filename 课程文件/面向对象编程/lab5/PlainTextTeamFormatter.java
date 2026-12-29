import imp.Team;
import imp.Student;
import imp.Teacher;

/**
 * 文本展示
 *
 * @author 吕昊临
 * @version 1.0
 *
 */
public class PlainTextTeamFormatter implements TeamFormatter {
        
    private static PlainTextTeamFormatter singletonInstance;

    private PlainTextTeamFormatter() {}

    public static synchronized PlainTextTeamFormatter getSingletonInstance() {
        if(singletonInstance == null) {
            singletonInstance = new PlainTextTeamFormatter();
        }
        return singletonInstance;
    }
    @Override
    public String formatTeam(Team team) {

        StringBuilder sb = new StringBuilder();
        sb.append("Team {\n")
            .append("\tteamId : ").append(team.getTeamId()).append("\n")
            .append("\tteamName : ").append(team.getTeamName()).append("\n")
            .append("\tdepartment : ").append(team.getDepartment()).append("\n")
            .append("\tcreator {").append("\n")
                .append("\t\tid : ").append(team.getCreator().getId()).append("\n")
                .append("\t\tname : ").append(team.getCreator().getName()).append("\n")
                .append("\t\tphoneNo : ").append(team.getCreator().getPhoneNo()).append("\n")
                .append("\t\temail : ").append(team.getCreator().getEmail()).append("\n")
                .append("\t\tstudentNo : ").append(team.getCreator().getStudentNo()).append("\n")
                .append("\t\tgender : ").append(team.getCreator().getGender() ? "女" : "男").append("\n")
                .append("\t\tgrade : ").append(team.getCreator().getGrade()).append("\n")
                .append("\t\tdepartment : ").append(team.getCreator().getDepartment()).append("\n")
            .append("\t}").append("\n")
            .append("\tstudentList {\n");
            
        for(Student s : team.getStudentList()) {
            sb.append("\t\tstudent { \n")
                .append("\t\t\tid : ").append(s.getId()).append("\n")
                .append("\t\t\tname : ").append(s.getName()).append("\n")
                .append("\t\t\tphoneNo : ").append(s.getPhoneNo()).append("\n")
                .append("\t\t\temail : ").append(s.getEmail()).append("\n")
                .append("\t\t\tstudentNo : ").append(s.getStudentNo()).append("\n")
                .append("\t\t\tgender : ").append(s.getGender() ? "女" : "男").append("\n")
                .append("\t\t\tgrade : ").append(s.getGrade()).append("\n")
                .append("\t\t\tdepartment : ").append(s.getDepartment()).append("\n")
                .append("\t\t}\n");
        }
        sb.append("\t}\n")
        .append("\tteacherList {\n");
        for(Teacher t : team.getTeacherList()) {
            sb.append("\t\tteacher { \n")
                .append("\t\t\tid : ").append(t.getId()).append("\n")
                .append("\t\t\tname : ").append(t.getName()).append("\n")
                .append("\t\t\tphoneNo : ").append(t.getPhoneNo()).append("\n")
                .append("\t\t\temail : ").append(t.getEmail()).append("\n")
                .append("\t\t\tteachertNo : ").append(t.getTeacherNo()).append("\n")
                .append("\t\t\tdepartment : ").append(t.getDepartment()).append("\n")
                .append("\t\t}\n");
        }
        sb.append("\t}\n");
        sb.append("}");
        return sb.toString();
    }
}
