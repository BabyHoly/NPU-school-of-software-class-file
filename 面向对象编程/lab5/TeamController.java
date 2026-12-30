import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import imp.Student;
import imp.Teacher;
import imp.Team;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.util.StringConverter;

 /** 
 * @ClassName TeamController
 * @author 吕昊临
 * @Description 和fxml的控制接口
 * @date 2023年11月15日
 * @version 1.0.0 
 */
public class TeamController {
    
    @FXML
    private Button readFileButton;

    @FXML
    private Button plainTextButton;

    @FXML
    private Button HTMLbutton;

    @FXML
    private Button XMLButton;

    @FXML
    private ComboBox<Team> teamSelectCombo;

    @FXML
    private TextArea teamInfoArea;
    
    List<Team> teamlist = new ArrayList<Team>();

    /** 
	* @Title init 
	* @Description 将Team转成String
	* @return void
	*/ 
    public void init() {
        teamSelectCombo.setConverter(new StringConverter<Team>() {
            
            @Override
            public String toString(Team object) {
                return object.getTeamId();
            }

            @Override
            public Team fromString(String string) {
                return null;
            }
        });
    }

    /** 
	* @Title  onReadFileButtonAction
	* @Description ReadFileButton的响应
	* @return void
	*/ 
    public void onReadFileButtonAction() {
        teamlist.clear();
        teamSelectCombo.getItems().clear();
        teamInfoArea.clear();
        try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(ActivityApp.class.getResource("team.dat").getPath()),"UTF-8"))) {

            String line = br.readLine();
            while(line != null) {
                System.out.println(line);
                if(!line.equals("")) {
                    Team team = praseTeamfromString(line);
                    if(team != null) {
                        teamlist.add(team);
                        teamSelectCombo.getItems().add(team);
                    }
                }
                line = br.readLine();
            }
            teamInfoArea.setText("文件加载成功");
        } catch(IOException e) {
            e.printStackTrace();
        };
    }

    /** 
	* @Title  onteamSelectComboActio
	* @Description teamSelectCombo的响应
	* @return void
	*/
    public void onteamSelectComboAction() {

    }

    /** 
	* @Title  onplainTextAction
	* @Description 按plainText格式打印
	* @return void
	*/
    public void onplainTextAction() {
        teamInfoArea.clear();
        if(teamSelectCombo.getValue() == null) {
            return;
        }
        teamInfoArea.setText(PlainTextTeamFormatter.getSingletonInstance().formatTeam(teamSelectCombo.getValue()));
    }

    /** 
	* @Title  onHTMLAction
	* @Description 按HTML格式打印
	* @return void
	*/
    public void onHTMLAction() {
        teamInfoArea.clear();
        if(teamSelectCombo.getValue() == null) {
            return;
        }
        teamInfoArea.setText(HTMLTeamFormatter.getSingletonInstance().formatTeam(teamSelectCombo.getValue()));
    }

    /** 
	* @Title  onXMLAction
	* @Description 按XML格式打印
	* @return void
	*/
    public void onXMLAction() {
        teamInfoArea.clear();
        if(teamSelectCombo.getValue() == null) {
            return;
        }
        teamInfoArea.setText(XMLTeamFormatter.getSingletonInstance().formatTeam(teamSelectCombo.getValue()));
    }

    /** 
	* @Title  praseTeamfromString
	* @Description 把读取的字符串拆解成Team
	* @return Team
	*/
    private Team praseTeamfromString(String line) {
        try{
            String[] strArray = line.split("_");
            Team team = null;
            String teamId = null;
            String teamName = null;
            String department = null;
            Student creator = null;
            List<Student> students = new ArrayList<Student>();
            List<Teacher> teachers = new ArrayList<Teacher>();
            for(int i = 0;i < strArray.length;i++) {
                if(strArray[i].equals("Team")) {
                 teamId = strArray[++i];
                    teamName = strArray[++i];
                    department = strArray[++i];
                }
                else if(strArray[i].equals("Creator")) {
                    creator = new Student(strArray[++i], strArray[++i], strArray[++i], strArray[++i], strArray[++i], strArray[++i].equals("男")?false:true, strArray[++i], strArray[++i]);
                } 
                else if(strArray[i].equals("Student")) {
                    Student student = new Student(strArray[++i], strArray[++i], strArray[++i], strArray[++i], strArray[++i], strArray[++i].equals("男")?false:true, strArray[++i], strArray[++i]);
                    students.add(student);
                }
                else if(strArray[i].equals("Teacher")) {
                    Teacher teacher = new Teacher(strArray[++i],strArray[++i],strArray[++i],strArray[++i],strArray[++i],strArray[++i]);
                    teachers.add(teacher);
                }
            }
            team = new Team(teamId,teamName,department,creator);
            team.getStudentList().addAll(students);
            team.getTeacherList().addAll(teachers);
            return team;
        } catch(Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
