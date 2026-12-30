public class Teacher extends User{
    boolean type ;

    public boolean isType() {
        return type;
    }

    public void setType(boolean type) {
        this.type = type;
    }

    public Teacher(String id, String name, String phoneNo, String email, String department, boolean if_remain, boolean type) {
        super(id, name, phoneNo, email, department, if_remain);
        this.type = type;
    }
}
