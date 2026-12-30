package imp;

import java.util.Date;

/**
 * @ClassName PartyActivity
 * @author 吕昊临
 * @Description 构建PartyActivity
 * @date 2023年10月19日 下午11:30:50
 * @version 1.0.0
 */

public class PartyActivity extends Activity {
    private String theme;
    private String classification;
    
    public PartyActivity(String initid,String initname,Date initstartTime,Date initendTime,String initdescription,String initsite,String inittheme,String initclassification)
    {
        super(initid,initname,initstartTime,initendTime,initdescription,initsite);
        theme=inittheme;
        classification=initclassification;
    }

    public String getTheme()
    {
        return theme;
    }

    public String getCLassification()
    {
        return classification;
    }

    public String toString()
    {
        return super.toString()+"_theme: "+theme+"_classification: "+classification;
    }
}
