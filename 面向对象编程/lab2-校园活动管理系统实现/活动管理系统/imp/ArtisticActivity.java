package imp;

import java.util.Date;

/**
 * @ClassName ArtisticActivity
 * @author 吕昊临
 * @Description 构建ArtisticActivity
 * @date 2023年10月19日 下午11:19:12
 * @version 1.0.0
 */

public class ArtisticActivity extends Activity {
    private String type;

    public ArtisticActivity(String initid,String initname,Date initstartTime,Date initendTime,String initdescription,String initsite,String inittype)
    {
        super(initid,initname,initstartTime,initendTime,initdescription,initsite);
        type=inittype;
    }

    public String getType()
    {
        return type;
    }

    public String toString()
    {
        return super.toString()+"_type: "+type;
    }
}
