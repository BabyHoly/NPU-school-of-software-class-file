package imp;

/** 
 * @ClassName FolderItem
 * @author 吕昊临
 * @Description 文件项目类
 * @date 2023年11月18日
 * @version 1.0.0 
 */
public class FolderItem {
    
    private String name;
    private String path;
    private Owner owner;
    
    public FolderItem(String name, String path, Owner owner) {
        this.name = name;
        this.path = path;
        this.owner = owner;
    }

    /** 
	* @Title getName
	* @Description 返回文件项目名
	* @return String
	*/
    public String getName() {
        return name;
    }

    /** 
	* @Title getPath
	* @Description 返回文件项目路径
	* @return String
	*/
    public String getPath() {
        return path;
    }

    /** 
	* @Title getOwner
	* @Description 返回文件项目所有人信息
	* @return Owner
	*/
    public Owner getOwner() {
        return owner;
    }

    /** 
	* @Title equals
	* @Description 判断name是否相同
	* @return boolean
	*/
    public boolean equals(Object o) {
        if(o instanceof FolderItem)
        {
            FolderItem e=(FolderItem)o;
            return this.name==e.name;
        }
        else
        {
            return false;
        }
    }

}
