import java.io.IOException;
import java.util.Scanner;

public class Chairteacher_student_management {
    public static void chairteacher_management(Activity activity) {
        System.out.println("请选择列表中的老师");
        boolean def=true;
        do {
            int i=0;
            for(User u:Database.getUsers()) {
                if(u instanceof Teacher) {
                    System.out.println(++i);
                    System.out.println(u.getName());
                }
            }
            int choice=0;
            while(i!=0){
                try {
                    try (Scanner scanner = new Scanner(System.in)) {
                        choice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                    if(choice>i) {
                        throw new IOException();
                    }
                    i=0;
                }catch(IOException ioe) {
                    ioe.printStackTrace();
                }
            }
            for(User u:Database.getUsers()) {
                if(u instanceof Teacher) {
                    i++;
                    if(i==choice) {
                        activity.addChargeTeacher((Teacher)u);
                        System.out.println("添加成功！");
                    }
                }
            }
            System.out.println("是否继续添加:1.是 2.否");
            while(i!=0){
                try {
                    try (Scanner scanner = new Scanner(System.in)) {
                        choice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                    if(!(choice==1||choice==2)) {
                        throw new IOException();
                    }
                    if(choice==1) {
                        def=true;
                    }
                    else {
                        def=false;
                    }
                    i=0;
                }catch(IOException ioe) {
                    ioe.printStackTrace();
                }
            }
        }while(def);
    }

    public static void chairstudent_management(Activity activity) {
        System.out.println("请选择列表中的学生");
        boolean def=true;
        do {
            int i=0;
            for(User u:Database.getUsers()) {
                if(u instanceof Student) {
                    System.out.println(++i);
                    System.out.println(u.getName());
                }
            }
            int choice=0;
            while(i!=0){
                try {
                    try (Scanner scanner = new Scanner(System.in)) {
                        choice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                    if(choice>i) {
                        throw new IOException();
                    }
                    i=0;
                }catch(IOException ioe) {
                    ioe.printStackTrace();
                }
            }
            for(User u:Database.getUsers()) {
                if(u instanceof Student) {
                    i++;
                    if(i==choice) {
                        activity.addChargeStudent((Student)u);
                        System.out.println("添加成功！");
                    }
                }
            }
            System.out.println("是否继续添加:1.是 2.否");
            while(i!=0){
                try {
                    try (Scanner scanner = new Scanner(System.in)) {
                        choice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                    if(!(choice==1||choice==2)) {
                        throw new IOException();
                    }
                    if(choice==1) {
                        def=true;
                    }
                    else {
                        def=false;
                    }
                    i=0;
                }catch(IOException ioe) {
                    ioe.printStackTrace();
                }
            }
        }while(def);
    }
}
