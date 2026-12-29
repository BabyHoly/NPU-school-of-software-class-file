import java.util.Scanner;

public class Community_register {
    public void register_community(Student student){
        int n=getchoice();
        Community community;
        System.out.println("输入两个片段分别是名字和类型，True是体育，False是文艺");
        Scanner scanner =new Scanner(System.in);
        String name=scanner.next();
        boolean type=Boolean.parseBoolean(scanner.next());
        community=new Community(name,student,type);
        Database.AddCommunities(community);
    }
    public int getchoice() {
        System.out.println("输入0-1的数字，0表示art 1表示PE");
        Scanner scanner = new Scanner(System.in);
        int n;
        while (true) {
            try {
                String s = scanner.nextLine();
                if (s == null) {
                    throw new EmptyException("不要输入空字符");
                }
                n = Integer.parseInt(s);
                if (n < 0 || n >= 2) {
                    throw new OutofRangeException("输入0或1");
                } else {
                    break;
                }
            } catch (EmptyException nfe) {
                System.out.println("不要输入空字符串");
            } catch (OutofRangeException iae) {
                System.out.println("请输入取值范围内的数值");
            } catch (NumberFormatException nfe) {
                System.out.println("不要输入非法字符串");
            }
        }
        return n;
    }
}
