package imp;

/**
 * @ClassName User
 * @author 吕昊临
 * @Description 构建User
 * @date 2023年10月20日 上午00:50:53
 * @version 1.0.0
 */

public class User {
    private String id;
    private String name;
    private String phoneNo;
    private String email;
    public User(String initid,String initname,String initphoneNo,String initemail)
    {
        id=initid;
        name=initname;
        phoneNo=initphoneNo;
        email=initemail;
    }
    
    public String getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getPhoneNo()
    {
        return phoneNo;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email=email;
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public String toString()
    {
        return "id: "+id+"_name: "+name+"_phonrNo: "+phoneNo+"_Email: "+email;
    }

    public boolean equals(Object o)
    {
        if(o instanceof User)
        {
            User e=(User)o;
            return this.id==e.id;
        }
        else
        {
            return false;
        }
    }
}
