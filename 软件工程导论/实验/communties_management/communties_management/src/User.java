public class User {
    private String id;
    private String name;
    private String phoneNo;
    private String email;
    private String department;
    private String password;

    public User() {
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isIf_remain() {
        return if_remain;
    }

    public void setIf_remain(boolean if_remain) {
        this.if_remain = if_remain;
    }

    private boolean if_remain;//判断该数据是否删除

    public User(String id, String name, String phoneNo, String email, String department, boolean if_remain) {
        this.id = id;
        this.name = name;
        this.phoneNo = phoneNo;
        this.email = email;
        this.department = department;
        this.if_remain = if_remain;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
