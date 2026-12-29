package imp;

/**
 * @ClassName Organizer
 * @author 吕昊临
 * @Description 构建Organizer
 * @date 2023年10月19日 下午11:23:10
 * @version 1.0.0
 */

public class Organizer extends User {
    private String unit;
    
    public Organizer(String initid,String initname,String initphoneNo,String initemail,String initunit)
    {
        super(initid,initname,initphoneNo,initemail);
        unit=initunit;
    }

    public String getUnit()
    {
        return unit;
    }

    public String toString()
    {
        return super.toString()+"_unit: "+unit;
    }
}
