import java.util.Scanner;

public class Activity_search {
    public static Activity searchActivity(String name) {
        for(Activity a:Database.getActivities()) {
            if(a.getName().equals(name)) {
                return a;
            }
        }
        return null;
    }
}
