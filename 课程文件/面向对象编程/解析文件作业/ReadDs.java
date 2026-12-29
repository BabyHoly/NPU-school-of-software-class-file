import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.dom4j.*;
import org.dom4j.io.SAXReader;

import cn.edu.nwpu.soft.DoctoralStudent;
import cn.edu.nwpu.soft.StudentInfo;

public class ReadDs implements ReadStudent {

    @Override
    public ArrayList<StudentInfo> Read() throws IOException{
        BufferedReader br3 = new BufferedReader(new InputStreamReader(new FileInputStream("ds.xml"), "UTF-8"));
        String inf = br3.readLine();
        while (inf != null) {
            if (inf.equals("")) {
            inf = br3.readLine();
            continue;
        }
            inf = br3.readLine();
        }
        List<StudentInfo> dcstudents = new ArrayList<>();
        InputStreamReader ip = new InputStreamReader(new FileInputStream("ds.xml"), "UTF-8");
        SAXReader sax = new SAXReader();
        Document document = null;
        try {
            document = sax.read(ip);
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        Element root = document.getRootElement();
        List<Element> elements = root.elements();
        for (Element element : elements) {
            String studentName = element.elementText("studentName");
            String studentNumber = element.elementText("studentNumber");
            String gander = element.elementText("gander");
            String birthday = element.elementText("birthday");
            String acadecmy = element.elementText("acadecmy");
            String major = element.elementText("major");
            String supervisor = element.elementText("supervisor");
            String researchFields = element.elementText("researchFields");
            DoctoralStudent dr = null;
            try {
                dr = new DoctoralStudent(studentNumber, studentName, gander.charAt(0),new SimpleDateFormat("yyyy年MM月dd日").parse(birthday), acadecmy, major, supervisor, researchFields);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            dcstudents.add(dr);
        }
        ArrayList<StudentInfo> s = new ArrayList<>();
        for(int i = 0; i<dcstudents.size();i++) {
            s.add(dcstudents.get(i));
        }
        br3.close();
        return s;
    }
    
}
