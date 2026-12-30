import java.io.IOException;
import java.util.ArrayList;

import org.dom4j.DocumentException;

import cn.edu.nwpu.soft.StudentInfo;

public interface ReadStudent {
    public ArrayList<StudentInfo> Read() throws IOException, DocumentException;
}
