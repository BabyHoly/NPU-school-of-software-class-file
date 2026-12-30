package imp;

/** 
 * @ClassName Owner
 * @author 吕昊临
 * @Description 文件项目所有人
 * @date 2023年11月18日
 * @version 1.0.0 
 */
public class Owner {
    
    private String id;
    private String name;
    
    public Owner(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /** 
	* @Title getID
	* @Description 返回文件项目所有人id
	* @return String
	*/
    public String getID() {
        return id;
    }

    /** 
	* @Title getName
	* @Description 返回文件所有人姓名
	* @return String
	*/
    public String getName() {
        return name;
    }

}
