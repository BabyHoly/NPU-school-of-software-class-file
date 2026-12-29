import imp.Student;
import imp.Teacher;
import imp.Team;

/**
 * XML展示
 *
 * @author 吕昊临
 * @version 1.0
 *
 */
public class XMLTeamFormatter implements TeamFormatter {
    private static XMLTeamFormatter singletonInstance;

    private XMLTeamFormatter() {}

    public static synchronized XMLTeamFormatter getSingletonInstance() {
        if(singletonInstance == null) {
            singletonInstance = new XMLTeamFormatter();
        }
        return singletonInstance;
    }
    @Override
    public String formatTeam(Team team) {
        
        StringBuilder sb = new StringBuilder();
        sb.append("<Team teamId=").append("\"").append(team.getTeamId()).append("\" ")
				.append("teamName=\"").append(team.getTeamName()).append("\" ")
				.append("department=\"").append(team.getDepartment()).append("\">").append("\n")
		        .append("\t<Creator ")
				.append("id=\"").append(team.getCreator().getId()).append("\" ")
				.append("name=\"").append(team.getCreator().getName()).append("\" ")
				.append("phoneNo=\"").append(team.getCreator().getPhoneNo()).append("\" ")
				.append("email=\"").append(team.getCreator().getEmail()).append("\" ")
				.append("studentNo=\"").append(team.getCreator().getStudentNo()).append("\" ")
				.append("gender=\"")
		        .append(team.getCreator().getGender()?"女":"男")
		        .append("\" ").append("grade=\"").append(team.getCreator().getGrade()).append("\" ")
				.append("department=\"").append(team.getCreator().getDepartment()).append("\"/>").append("\n")
		        .append("\t<StudentList>").append("\n");
		for(Student s:team.getStudentList()) {
			sb.append("\t\t<Student ")
					.append("id=\"").append(s.getId()).append("\" ")
					.append("name=\"").append(s.getName()).append("\" ")
					.append("phoneNo=\"").append(s.getPhoneNo()).append("\" ")
					.append("email=\"").append(s.getEmail()).append("\" ")
					.append("studentNo=\"").append(s.getStudentNo()).append("\" ")
					.append("gender=\"")
			        .append(s.getGender()?"女":"男")
			        .append("\" ").append("grade=\"").append(s.getGrade()).append("\" ")
					.append("department=\"").append(s.getDepartment()).append("\"/>").append("\n");
		}
		sb.append("\t</StudentList>").append("\n")
		.append("\t<TeacherList>").append("\n");
		for(Teacher t:team.getTeacherList()){
			sb.append("\t\t<Teacher ")
					.append("id=\"").append(t.getId()).append("\" ")
					.append("name=\"").append(t.getName()).append("\" ")
					.append("phoneNo=\"").append(t.getPhoneNo()).append("\" ")
					.append("email=\"").append(t.getEmail()).append("\" ")
					.append("teacherNo=\"").append(t.getTeacherNo()).append("\" ")
					.append("department=\"").append(t.getDepartment()).append("\"/>").append("\n");
		}
		sb.append("\t</TeacherList>").append("\n");
		sb.append("</Team>").append("\n");
		return sb.toString();
    }
}
