import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import cn.edu.nwpu.soft.*;

public class Application {
    private ArrayList<StudentInfo> undergraduateStudents;
    private ArrayList<StudentInfo> graduateStudents;
    private ArrayList<StudentInfo> doctoralStudents;
    private static BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
    private static PrintWriter stdErr = new PrintWriter(System.err, true);

    public Application() {
        this.undergraduateStudents = new ArrayList<>();
        this.graduateStudents = new ArrayList<>();
        this.doctoralStudents = new ArrayList<>();;
    }

    private void load() throws IOException {
        ReadUs readUs = new ReadUs();
        ArrayList<StudentInfo> us = readUs.Read();
        undergraduateStudents.addAll(us);
        ReadGs readGs = new ReadGs();
        ArrayList<StudentInfo> gs = readGs.Read();
        graduateStudents.addAll(gs);
        ReadDs readDs = new ReadDs();
        ArrayList<StudentInfo> ds = readDs.Read();
        doctoralStudents.addAll(ds);
        System.out.println("读取成功");
    }

    public void run() throws IOException {
        try{
            load();
        }catch(IOException ioe){
            ioe.printStackTrace();
        }
        System.out.println("请选择功能\n[A]打印全部学生信息\n[B]新增一个本科生\n[C]新增一个研究生\n[D]新增一个博士生\n[E]按学号查找学生\n[F]按姓名查找学生\n[G]学生排序");
        char choice = getChoice();
        if(choice == 'A') {
            disPlay();
        }else if(choice == 'B') {
            addUs();
        }else if(choice == 'C') {
            addGs();
        }else if(choice == 'D') {
            addDs();
        }else if(choice == 'E') {
            String studentNumber = null;
            System.out.println("输入学号：");
            try{
                studentNumber = new BufferedReader(new InputStreamReader(System.in)).readLine();
            }catch(IOException ioe){
                ioe.printStackTrace();
            }
            searchStudentbyNumber(studentNumber);
        }else if(choice == 'F') {
            String studentName = null;
            System.out.println("输入姓名：");
            try{
                studentName = new BufferedReader(new InputStreamReader(System.in)).readLine();
            }catch(IOException ioe){
                ioe.printStackTrace();
            }
            searchStudentbyName(studentName);
        }else if(choice == 'G') {
            sortStudents();
        }
    }

    private char getChoice() throws IOException {
        char input;
        do {
            try {
                String userInput = stdIn.readLine();
                input = userInput.charAt(0);
                if (input >= 'A' && input <= 'H') {
                    break;
                } else {
                    stdErr.println("Invalid choice: " + input);
                }
            } catch (NumberFormatException nfe) {
                stdErr.println(nfe);
            }
        } while (true);
        return input;
    }

    private void disPlay() {
        for(int i = 0; i < undergraduateStudents.size(); i++) {
            UndergraduateStudent us = (UndergraduateStudent)(undergraduateStudents.get(i));
            System.out.println(us.toString());
        }
        for(int i = 0; i < graduateStudents.size(); i++) {
            GraduateStudent gs = (GraduateStudent)(graduateStudents.get(i));
            System.out.println(gs.toString());
        }
        for(int i = 0; i < doctoralStudents.size(); i++) {
            DoctoralStudent ds = (DoctoralStudent)(doctoralStudents.get(i));
            System.out.println(ds.toString());
        }
    }

    private void addUs() throws IOException {
        System.out.println("输入信息,用_分割: ");
        String info = null;
        info = new BufferedReader(new InputStreamReader(System.in)).readLine();
        do{
            try{
                String studentNumber = null;
                String studentName = null;
                char gander;
                Date birthday = null;
                String academy = null;
		        String major = null;
                String tutor = null;
                String[] s = info.split("_");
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
                undergraduateStudents.add(student);
                break;
            }catch(Exception e){
                e.printStackTrace();
            }
            System.out.println("重新输入：");;
        }while(true);
    }
    
    private void addGs() throws IOException {
        System.out.println("输入信息,用_分割: ");
        String info = null;
        info = new BufferedReader(new InputStreamReader(System.in)).readLine();
        do{
            try{
                String studentNumber = null;
                String studentName = null;
                char gander;
                Date birthday = null;
                String academy = null;
		        String major = null;
                String supervisor = null;
                String[] s = info.split("_");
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
                supervisor = s[6];
                GraduateStudent student = new GraduateStudent(studentNumber, studentName, gander, birthday, academy, major,supervisor);
                graduateStudents.add(student);
                break;
            }catch(Exception e){
                e.printStackTrace();
            }
            System.out.println("重新输入：");;
        }while(true);
    }

    private void addDs() throws IOException {
        System.out.println("输入信息,用_分割: ");
        String info = null;
        info = new BufferedReader(new InputStreamReader(System.in)).readLine();
        do{
            try{
                String studentNumber = null;
                String studentName = null;
                char gander;
                Date birthday = null;
                String academy = null;
		        String major = null;
                String supervisor = null;
                String researchFields = null;
                String[] s = info.split("_");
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
                supervisor = s[6];
                researchFields = s[7];
                DoctoralStudent student = new DoctoralStudent(studentNumber, studentName, gander, birthday, academy, major,supervisor,researchFields);
                doctoralStudents.add(student);
                break;
            }catch(Exception e){
                e.printStackTrace();
            }
            System.out.println("重新输入：");;
        }while(true);
    }

    private void searchStudentbyNumber(String studentNumber) {
        for(int i = 0; i < undergraduateStudents.size(); i++) {
            UndergraduateStudent us = (UndergraduateStudent)(undergraduateStudents.get(i));
            if(studentNumber.equals(us.getStudentNumber())) {
                System.out.println(us.toString());
                return;
            }
        }
        for(int i = 0; i < graduateStudents.size(); i++) {
            GraduateStudent gs = (GraduateStudent)(graduateStudents.get(i));
            if(studentNumber.equals(gs.getStudentNumber())) {
                System.out.println(gs.toString());
                return;
            }
        }
        for(int i = 0; i < doctoralStudents.size(); i++) {
            DoctoralStudent ds = (DoctoralStudent)(doctoralStudents.get(i));
            if(studentNumber.equals(ds.getStudentNumber())) {
                System.out.println(ds.toString());
                return;
            }
        }
        System.out.println("未找到");
    }

    private void searchStudentbyName(String studentName) {
        int search = 0;
        for(int i = 0; i < undergraduateStudents.size(); i++) {
            UndergraduateStudent us = (UndergraduateStudent)(undergraduateStudents.get(i));
            if(studentName.equals(us.getStudentNumber())) {
                System.out.println(us.toString());
                search=1;
            }
        }
        for(int i = 0; i < graduateStudents.size(); i++) {
            GraduateStudent gs = (GraduateStudent)(graduateStudents.get(i));
            if(studentName.equals(gs.getStudentNumber())) {
                System.out.println(gs.toString());
                search=1;
            }
        }
        for(int i = 0; i < doctoralStudents.size(); i++) {
            DoctoralStudent ds = (DoctoralStudent)(doctoralStudents.get(i));
            if(studentName.equals(ds.getStudentNumber())) {
                System.out.println(ds.toString());
                search=1;
            }
        }
        if(search==0) {
            System.out.println("未找到");
        }
    }

    private void sortStudents() {
        ArrayList<UndergraduateStudent> uss = new ArrayList<>();
        ArrayList<StudentInfo> us = sort(undergraduateStudents);
        for(int i = 0;i<undergraduateStudents.size();i++) {
            uss.add((UndergraduateStudent)us.get(i));
        }
        ArrayList<GraduateStudent> gss = new ArrayList<>();
        ArrayList<StudentInfo> gs = sort(graduateStudents);
        for(int i = 0;i<graduateStudents.size();i++) {
            gss.add((GraduateStudent)gs.get(i));
        }
        ArrayList<DoctoralStudent> dss = new ArrayList<>();
        ArrayList<StudentInfo> ds = sort(doctoralStudents);
        for(int i = 0;i<doctoralStudents.size();i++) {
            dss.add((DoctoralStudent)ds.get(i));
        }
        for(int i = 0; i < uss.size(); i++) {
            System.out.println(uss.get(i).toString());
        }
        for(int i = 0; i < gss.size(); i++) {
            System.out.println(gss.get(i).toString());
        }
        for(int i = 0; i < dss.size(); i++) {
            System.out.println(dss.get(i).toString());
        }
    }

    private ArrayList<StudentInfo> sort(ArrayList<StudentInfo> students) {
        ArrayList<StudentInfo> l = new ArrayList<>();
        for(int i = 0; i<students.size();i++) {
            l.add(students.get(i));
        }
        int n = l.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (l.get(j).getBirthday().compareTo(l.get(minIndex).getBirthday())>0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                StudentInfo temp = l.get(i);
                l.set(i,l.get(minIndex));
                l.set(minIndex,temp);
            }
        }
        return l;
    }
}

