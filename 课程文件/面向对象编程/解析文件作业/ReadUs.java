import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import cn.edu.nwpu.soft.StudentInfo;
import cn.edu.nwpu.soft.UndergraduateStudent;

public class ReadUs implements ReadStudent {

    @Override
    public ArrayList<StudentInfo> Read() throws IOException {
        BufferedReader bufferedreader = new BufferedReader(new InputStreamReader(new FileInputStream("us.txt"), "UTF-8"));
        ArrayList<StudentInfo> students = new ArrayList<>();
        String line = bufferedreader.readLine();
        //studentNumber_studentName_gander_birthday_academy_major_tutor
        String studentNumber = null;
        String studentName = null;
        char gander;
        Date birthday = null;
        String academy = null;
		String major = null;
        String tutor = null;
        while(line!=null&&!(line.equals(""))) {
            String[] s = line.split("_");
            studentNumber = s[0];
            studentName = s[1];
            gander = s[2].charAt(0);
            SimpleDateFormat format = new SimpleDateFormat("yyyy年MM月dd日");
            try {
                birthday = format.parse(s[3]);
            }catch(ParseException pe) {
                pe.printStackTrace();
            }
            academy = s[4];
            major = s[5];
            tutor = s[6];
            UndergraduateStudent student = new UndergraduateStudent(studentNumber, studentName, gander, birthday, academy, major,tutor);
            students.add(student);
            line = bufferedreader.readLine();
        }
        bufferedreader.close();
        return students;
    }
}
