import java.io.IOException;
import java.util.Scanner;

public class Community_info_change {
    public static void change(Community community) {
        System.out.println("选择要更改的信息:1.社团的名字 2.管理人 3.社团成员 4.社团指导老师 5。添加社团活动");
        int choice=0;
        while(true){
            try {
                try (Scanner scanner = new Scanner(System.in)) {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                if(choice<1||choice>5) {
                    throw new IOException();
                }
                break;
            }catch(IOException ioe) {
                ioe.printStackTrace();
            }
        }
        switch(choice) {
            case 1:changeName(community);
            case 2:changeCharger(community);
            case 3:changeMember(community);
            case 4:changeTeacher(community);
            case 5:addActivity(community);
        }
    }

    private static void changeName(Community community) {
        System.out.println("输入新名字：");
        try (Scanner scanner = new Scanner(System.in)) {
            String newName = scanner.nextLine();
            community.setName(newName);
        }
    }

    private static void changeCharger(Community community) {
        System.out.println("输入新的管理员姓名：");
        try (Scanner scanner = new Scanner(System.in)) {
            String chargerName = scanner.nextLine();
            community.addmember(community.getCharger());
            for(Student s:community.getMembers()) {
                if(s.getName().equals(chargerName)) {
                    community.setCharger(s);
                    return;
                }
            }
            System.out.println("未找到该成员");
        }
    }

    private static void changeMember(Community community) {
        int choice=0;
        System.out.println("1.添加 2.删除");
        while(true){
            try {
                try (Scanner scanner = new Scanner(System.in)) {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                if(choice<1||choice>2) {
                    throw new IOException();
                }
                break;
            }catch(IOException ioe) {
                ioe.printStackTrace();
            }
        }
        if(choice==1) {
            System.out.println("输入添加人员的Id");
            try (Scanner scanner = new Scanner(System.in)) {
                String chargerId = scanner.nextLine();
                for(User u:Database.getUsers()) {
                    if(u.getName().equals(chargerId)&&u instanceof Student) {
                        community.addmember((Student)u);
                        return;
                    }
                }
                System.out.println("未找到该成员");
            }
        }
        else {
            System.out.println("输入删除人员的Id");
        }
        try (Scanner scanner = new Scanner(System.in)) {
            String chargerId = scanner.nextLine();
            for(Student s:community.getMembers()) {
                if(s.getName().equals(chargerId)) {
                    community.removemember(s);
                    return;
                }
            }
            System.out.println("未找到该成员");
        }
    }

    private static void changeTeacher(Community community) {
        int choice=0;
        System.out.println("1.添加 2.删除");
        while(true){
            try {
                try (Scanner scanner = new Scanner(System.in)) {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                if(choice<1||choice>2) {
                    throw new IOException();
                }
                break;
            }catch(IOException ioe) {
                ioe.printStackTrace();
            }
        }
        if(choice==1) {
            System.out.println("输入添加人员的Id");
            try (Scanner scanner = new Scanner(System.in)) {
                String chargerId = scanner.nextLine();
                for(User u:Database.getUsers()) {
                    if(u.getName().equals(chargerId)&&u instanceof Teacher) {
                        community.addGuideTeacher((Teacher)u);
                        return;
                    }
                }
                System.out.println("未找到该成员");
            }
        }
        else {
            System.out.println("输入删除人员的Id");
        }
        try (Scanner scanner = new Scanner(System.in)) {
            String chargerId = scanner.nextLine();
            for(Teacher t:community.getGuideTeachers()) {
                if(t.getName().equals(chargerId)) {
                    community.removeGuideTeacher(t);
                    return;
                }
            }
            System.out.println("未找到该成员");
        }
    }

    private static void addActivity(Community community) {
        System.out.println("输入活动名:");
        try (Scanner scanner = new Scanner(System.in)) {
            String activityName = scanner.nextLine();
            for(Activity a:Database.getActivities()) {
                if(a.getName().equals(activityName)) {
                    community.addActivity(a);
                    return;
                }
            }
        }
    }
}
