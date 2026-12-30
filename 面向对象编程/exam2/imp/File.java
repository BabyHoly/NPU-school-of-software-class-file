package imp;

 /** 
 * @ClassName File
 * @author 吕昊临
 * @Description 文件
 * @date 2023年11月18日
 * @version 1.0.0 
 */
public class File extends FolderItem {
    
    private String extension;

    public File(String name, String path, Owner owner, String extension) {
        super(name, path, owner);
        this.extension = extension;
    }

    /** 
	* @Title getExtension
	* @Description 返回扩展名
	* @return String
	*/
    public String getExtension() {
        return extension;
    }

}
