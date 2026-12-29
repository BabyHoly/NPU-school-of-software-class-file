import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class Member_register {
    //该函数作用是在注册成员 一对一的关联关系
     private String password;
     private String passwordMatch;

    public void addUserToDatabase() throws IOException{
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(System.in));
        User user=new User();
        System.out.println("输入你的ID");
        String idNow=bufferedReader.readLine();
        for(User user1:Database.getUsers()){
            if(idNow.equals(user1.getId())){
                System.out.println("账号已经存在");
                return;
            }
        }
        boolean match=true;
        System.out.println("输密码");
        Scanner scanner=new Scanner(System.in);
        password= scanner.nextLine();
        while(match){
            System.out.println("你再输入一次");
            Scanner scanner1=new Scanner(System.in);
            passwordMatch= scanner1.nextLine();
            if(passwordMatch.equals(password)) {
                System.out.println("密码输入正确");
                user.setPassword(password);
                match = false;
            }
        }
        chooseType(user);
    }
    public void chooseType(User user) throws IOException{
        int i=getChoice();
        Scanner scanner=new Scanner(System.in);
        if(i==1){
            System.out.println("读取老师信息id,name,phoneNo,email,department,type,中间用空格分开最后的老师是文艺还是体育以0或1结尾");
            String id=scanner.next();
            String name=scanner.next();
            String phoneNo=scanner.next();
            String email=scanner.next();
            String department=scanner.next();
            boolean type;
            int a=scanner.nextInt();
            if(a==0){
                type=true;
            }else {
                type=false;
            }
            Teacher teacher=new Teacher(id,name,phoneNo,email,department,true,type);
            teacher.setPassword(user.getPassword());
            Database.getUsers().add(teacher);
            System.out.println("注册成功");
            Database.writeInUsers();
        }
        else{
            System.out.println("读取学生信息id,name,phoneNo,email,department,grade中间用空格分开");
            String id=scanner.next();
            String name=scanner.next();
            String phoneNo=scanner.next();
            String email=scanner.next();
            String department=scanner.next();
            String grade=scanner.next();
            Student student=new Student(id,name,phoneNo,email,department,true,grade);
            student.setPassword(user.getPassword());
            Database.getUsers().add(student);
            System.out.println("注册成功");
            for(User u:Database.getUsers()) {
                System.out.println(u.getName());
            }
            Database.writeInUsers();
        }

    }
    private int  getChoice() throws IOException  {
        int temp = -1,n=0;
        String s;
        System.out.println("1,2两个数字，1表示老师，2表示学生");
        while(temp==-1){
            try{
                Scanner scanner=new Scanner(System.in);
                s=scanner.nextLine();
                if(s==null){
                    throw new EmptyException("不要输入空字符串");
                }
                n = Integer.parseInt(s);
                if(n<0||n>3){
                    throw new OutofRangeException("请输入取值范围内的数值");
                }
                temp=n;
            }catch(EmptyException nfe){
                System.out.println("不要输入空字符串");
            }
            catch(OutofRangeException iae){
                System.out.println("请输入取值范围内的数值");
            }
            catch(NumberFormatException nfe){
                System.out.println("不要输入非法字符串");
            }
        }
        return temp;
    }

}
