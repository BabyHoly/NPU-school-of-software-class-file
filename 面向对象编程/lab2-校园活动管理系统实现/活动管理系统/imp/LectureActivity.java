package imp;

import java.util.Date;

/**
 * @ClassName LectureActivity
 * @author 吕昊临
 * @Description 构建LectureActivity
 * @date 2023年10月19日 下午11:20:50
 * @version 1.0.0
 */

public class LectureActivity extends Activity {
    private String keySpeaker;
    
    public LectureActivity(String initid,String initname,Date initstartTime,Date initendTime,String initdescription,String initsite,String initkeySpeaker)
    {
        super(initid,initname,initstartTime,initendTime,initdescription,initsite);
        keySpeaker=initkeySpeaker;
    }

    public String getKeySpeaker()
    {
        return keySpeaker;
    }

    public String toString()
    {
        return super.toString()+"_keySpeaker: "+keySpeaker;
    }
}
