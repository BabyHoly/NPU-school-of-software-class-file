import java.io.*;
import java.util.ArrayList;
import java.util.StringTokenizer;

import static java.lang.Boolean.parseBoolean;

public class Database {
    private static ArrayList<Activity> activities = new ArrayList<Activity>();
    private static ArrayList<Community> communities = new ArrayList<Community>();

    private static ArrayList<User> users = new ArrayList<User>();
    public static void AddActivities(Activity activity) {
        activities.add(activity);
    }

    public static void AddCommunities(Community community) {
        communities.add(community);
    }

    public static void AddUser(User user) {
        users.add(user);
    }

    public static void RemoveActivity(Activity activity) {
        for(Activity a:activities) {
            if(a.getName().equals(activity.getName())) {
                activities.remove(a);
            }
        }
    }
    public static void equals(){

    }

    public static ArrayList<Activity> getActivities() {
        return activities;
    }

    public static ArrayList<Community> getCommunities() {
        return communities;
    }

    public static ArrayList<User> getUsers() {
        return users;
    }
    public static void writeInUsers() throws IOException {
        File file=new File("user.txt");
        BufferedWriter bufferedWriter=new BufferedWriter(new FileWriter(file));
        for(User user:Database.getUsers()){
            bufferedWriter.write(user.toString()+"\n");
        }
    }
    public static void readUser() throws IOException{
        File file= new File("user.txt");
        BufferedReader bufferedReader=new BufferedReader(new FileReader(file));
        String line=bufferedReader.readLine();
        while (line !=null){
            Database.AddUser(readInToString(line));
        }
    }
    public static User readInToString(String line){
        StringTokenizer tokenizer=new StringTokenizer(line,"\\");
        try{
            /*
            *  "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", password='" + password + '\'' +
                ", if_remain=" + if_remain +
                '}'
                * */
            /*
    public Student(String id, String name, String phoneNo, String email, String department, boolean if_remain, String grade) {
        super(id, name, phoneNo, email, department, if_remain);
        this.grade = grade;
    }*/
            /*
    public Teacher(String id, String name, String phoneNo, String email, String department, boolean if_remain, boolean type) {
        super(id, name, phoneNo, email, department, if_remain);
        this.type = type;
    }
            * */
            String id=tokenizer.nextToken();
            String name=tokenizer.nextToken();
            String phoneNo=tokenizer.nextToken();
            String email=tokenizer.nextToken();
            String department=tokenizer.nextToken();
            boolean if_remain=parseBoolean(tokenizer.nextToken());
            String unKnow=tokenizer.nextToken();
            if(unKnow=="true"||unKnow=="false"){
                boolean nowKnow=parseBoolean(unKnow);
                Teacher teacher=new Teacher(id,name,phoneNo,email,department,true,nowKnow);
                return teacher;
            }else{
                Student student=new Student(id,name,phoneNo,email,department,true,unKnow);
                return student;
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
