import java.util.Scanner;

public class Activity_create {
    public void getCommunity_register() {
        int num = getchoice();
        Activity activity;
        if (num == 0) {
            System.out.println("请输入社团的名字，最大数量，type");
            Scanner scanner = new Scanner(System.in);
            String name = scanner.next();
            int n;
            while (true) {
                try {
                    String s = scanner.next();
                    if (s == null) {
                        throw new EmptyException("不要输入空字符");
                    }
                    n = Integer.parseInt(s);
                    if (n > 0) {
                        break;
                    } else {
                        throw new OutofRangeException("输入数字要大于0");
                    }
                } catch (EmptyException nfe) {
                    System.out.println("不要输入空字符串");
                } catch (OutofRangeException iae) {
                    System.out.println("请输入取值范围内的数值");
                } catch (NumberFormatException nfe) {
                    System.out.println("不要输入非法字符串");
                }
            }
            String type = scanner.next();
            activity = new Art_activity(name, n, type);
            Database.AddActivities(activity);
        } else {
            System.out.println("请输入社团的名字，最大数量，ball类型");
            Scanner scanner = new Scanner(System.in);
            String name = scanner.next();
            int n;
            while (true) {
                try {
                    String s = scanner.next();
                    if (s == null) {
                        throw new EmptyException("不要输入空字符");
                    }
                    n = Integer.parseInt(s);
                    if (n > 0) {
                        break;
                    } else {
                        throw new OutofRangeException("输入数字要大于0");
                    }
                } catch (EmptyException nfe) {
                    System.out.println("不要输入空字符串");
                } catch (OutofRangeException iae) {
                    System.out.println("请输入取值范围内的数值");
                } catch (NumberFormatException nfe) {
                    System.out.println("不要输入非法字符串");
                }
            }
            String ball = scanner.next();
            activity = new PE_activity(name, n, ball);
            Database.AddActivities(activity);
        }
    }

    public int getchoice() {
        System.out.println("输入0-1的数字，0表示art 1表示PE");
        int n;
        Scanner scanner = new Scanner(System.in);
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
