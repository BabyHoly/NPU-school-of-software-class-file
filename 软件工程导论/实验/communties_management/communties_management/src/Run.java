import com.sun.org.apache.xerces.internal.impl.dv.xs.TypeValidator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Run {
    private static User user;

    public static void login() throws IOException {
        System.out.println("0.注册 1.登录 2.退出");
        int choice = 0;
        while (true) {
            try  {
                BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(System.in));
                choice = Integer.parseInt(bufferedReader.readLine());
                if (!(choice == 0 || choice == 1 || choice == 2)) {
                    throw new NumberFormatException();
                }
                break;
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        if (choice == 0) {
            Member_register mr = new Member_register();
            mr.addUserToDatabase();
        } else if (choice == 1) {
            System.out.println("请输入账号(Id):");
            Scanner scanner = new Scanner(System.in);
            String Id = scanner.nextLine();
            System.out.println("请输入密码:");
            Scanner scanner2 = new Scanner(System.in);
            String passwardword = scanner2.nextLine();
            int def = 0;
            for(User u:Database.getUsers()) {
                System.out.println(u);
            }
            Database.readUser();
            for(User u:Database.getUsers()) {
                System.out.println(u);
                System.out.println(u.getId());
            }
            for (User u : Database.getUsers()) {
                String c=u.getDepartment();
                String a=u.getId();
                String b=u.getPassword();
                String e=u.getEmail();
                System.out.println(c);
                System.out.println(a);
                System.out.println(b);
                System.out.println(e);
                if (a.equals(Id) ) {
                    if(b.equals(passwardword)){
                        user = u;
                        System.out.println("登陆成功！" + "\n" + "欢迎您:" + u.getName());
                        def = 1;
                        break;
                    }
                }
            }
            if (def == 0) {
                System.out.println("账号或密码错误");
            } else if (def == 1) {
                run();
            }
        } else {
            return;
        }
        login();
    }

    public static void run() {
        while (true) {
            System.out.println("1.创建活动 2.搜索活动 3.社团注册 4.社团信息修改 5.团队管理 6.注销账号 7.退出");
            int choice = 0;
            Scanner scanner34 = new Scanner(System.in);
            while (true) {
                try {
                    choice = Integer.parseInt(scanner34.nextLine());
                    if (choice < 1 || choice > 7) {
                        throw new NumberFormatException();
                    }
                    break;
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
            switch (choice) {
                case 1:
                    new Activity_create().getCommunity_register();
                    break;
                case 2:
                    System.out.println("你要搜索的活动的名字");
                    Scanner scanner = new Scanner(System.in);
                    String name = scanner.nextLine();
                    Activity activity = Activity_search.searchActivity(name);
                    if(activity!=null) {
                        activity.show();
                    }
                    break;
                case 3:
                    if(user instanceof Student) {
                       new Community_register().register_community((Student)user); 
                    }
                    else {
                        System.out.println("老师不能创建社团");
                    }
                    break;
                case 4:
                    System.out.println("输入社团名：");
                    Scanner scanner1 = new Scanner(System.in);
                    String communityName = scanner1.nextLine();
                    int def=0;
                    for(Community c:Database.getCommunities()) {
                        if(c.getName().equals(communityName)) {
                            if(c.getCharger().equals(user)) {
                                Community_info_change.change(c);
                            }
                            else {
                                System.out.println("只有社团管理员才能修改社团信息");
                            }
                            def=1;
                        }
                    }
                    if(def==0) {
                        System.out.println("没有这个社团");
                    }
                    break;
                case 5:
                    System.out.println("输入你的队伍Id与活动的名字中间用“空格”隔开");
                    Scanner scanner2=new Scanner(System.in);
                    String s =scanner2.next();
                    String s2=scanner2.next();
                    Activity activity1=new Activity();
                    for(Activity activity2:Database.getActivities()){
                        if(activity2.getName().equals(s2)) {
                            activity1=activity2;
                        } else{
                            System.out.println("查无活动");
                            return;
                        }
                    }
                    Team team=new Team();
                    for(Team team1:activity1.getTeams()){
                        if(team1.getId().equals(s)){
                            team=team1;
                        }
                        else {
                            System.out.println("查无此队");
                            return;
                        }
                    }
                    Manage_person managePerson=new Manage_person();
                    if(user.getId().equals(team.getCapital().getId())){
                        System.out.println("你是队长你可以加人");
                        System.out.println("输入你的名字");
                        Scanner scanner3=new Scanner(System.in);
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
                        String id=scanner3.next();
                        String nam1e=scanner3.next();
                        String phoneNo=scanner3.next();
                        String email=scanner3.next();
                        String department=scanner3.next();
                        String grade=scanner3.next();
                        Student student=new Student(id,nam1e,phoneNo,email,department,true,grade);
                        if(user instanceof Student){
                            managePerson.addCapitalToTeam(team,(Student) user,student,activity1);
                        }else {
                            System.out.println("您是老师不能创建");
                        }

                    }
                    else{
                        System.out.println("你不是管理");
                    }
                case 6:
                    new Data_todeleteandchange().toDeleteChange(user.getId());
                    break; 
            }
            if(choice==6||choice==7) {
                break;
            }
        }

    }
}
