import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson2.JSON;

import cn.edu.nwpu.soft.GraduateStudent;
import cn.edu.nwpu.soft.StudentInfo;

public class ReadGs implements ReadStudent {

    @Override
    public ArrayList<StudentInfo> Read() throws IOException {
        List<GraduateStudent> grStudents = null;
        ArrayList<GraduateStudent> graduateStudents = new ArrayList<>();
        BufferedReader br2 = new BufferedReader(new InputStreamReader(new FileInputStream("gs.json"), "UTF-8"));
        String inf;
        String jsons = "";
        inf = br2.readLine();
        while (inf != null) {
            jsons += inf + '\n';
            inf = br2.readLine();
        }
        grStudents = JSON.parseArray(jsons.replace("\t", "").replace("\n", ""), GraduateStudent.class);
        graduateStudents.addAll(grStudents);
        ArrayList<StudentInfo> s = new ArrayList<>();
        for (int i = 0; i < graduateStudents.size(); i++) {
            s.add(graduateStudents.get(i));
        }
        br2.close();
        return s;
    }  
}
