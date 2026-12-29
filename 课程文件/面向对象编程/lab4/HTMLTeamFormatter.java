import imp.Student;
import imp.Teacher;
import imp.Team;

/**
 * HTML展示
 *
 * @author 吕昊临
 * @version 1.0
 *
 */
public class HTMLTeamFormatter implements TeamFormatter {
    private static HTMLTeamFormatter singletonInstance;

    private HTMLTeamFormatter() {}

    public static synchronized HTMLTeamFormatter getSingletonInstance() {
        if(singletonInstance == null) {
            singletonInstance = new HTMLTeamFormatter();
        }
        return singletonInstance;
    }
    @Override
    public String formatTeam(Team team) {
        
        StringBuilder sb = new StringBuilder();
		sb.append("<html>\n")
		.append("\t<body>\n")
		.append("\t\t<center><h2>Team Information</h2></center>\n")
		.append("\t\t").append(team.getTeamId()).append(" ").append(team.getTeamName()).append(" ").append(team.getDepartment()).append("<br>\n")
		.append("\t\tcreator[").append(team.getCreator().getId())
				.append(" ").append(team.getCreator().getName())
				.append(" ").append(team.getCreator().getPhoneNo())
				.append(" ").append(team.getCreator().getEmail())
				.append(" ").append(team.getCreator().getStudentNo()).append(" ")
		.append(team.getCreator().getGender()?"女":"男").append(" ")
		.append(team.getCreator().getGrade()).append(" ").append(team.getCreator().getDepartment()).append("]<br>\n")
		.append("\t\t<h3>StudentList</h3>\n")
		.append("\t\t<blockquote>\n");
		for(Student s:team.getStudentList()){
			sb.append("\t\t\t"+s.getId()).append(" ")
					.append(s.getName()).append(" ")
					.append(s.getPhoneNo()).append(" ")
					.append(s.getEmail()).append(" ")
					.append(s.getStudentNo()).append(" ")
			        .append(s.getGender()?"女":"男").append(" ")
			        .append(s.getGrade()).append(" ").append(s.getDepartment()).append("<br>\n");
		}
		sb.append("\t\t<ockquote>\n")
		.append("\t\t<h3>TeacherList</h3>\n")
		.append("\t\t<blockquote>\n");
		for(Teacher t:team.getTeacherList()) {
			sb.append("\t\t\t"+t.getId()).append(" ")
					.append(t.getName()).append(" ")
					.append(t.getPhoneNo()).append(" ")
					.append(t.getEmail()).append(" ")
					.append(t.getTeacherNo()).append(" ")
					.append(t.getDepartment()).append("<br>\n");
		}
		sb.append("\t\t<ockquote>\n")
		.append("\t</body>\n")
		.append("<ml>\n");
		return sb.toString();
    }
}
