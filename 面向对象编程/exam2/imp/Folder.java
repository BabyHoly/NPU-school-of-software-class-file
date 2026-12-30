package imp;
import java.util.ArrayList;
import java.util.Iterator;

/** 
 * @ClassName Folder
 * @author 吕昊临
 * @Description 文件夹
 * @date 2023年11月18日
 * @version 1.0.0 
 */
public class Folder extends FolderItem implements Iterable<FolderItem> {
    
    private ArrayList<FolderItem> folderItemList;

    public Folder(String name, String path, Owner owner) {
        super(name, path, owner);
        this.folderItemList = new ArrayList<>();
    }

    /** 
	* @Title addFolderItem
	* @Description 向 folderItemList中增加文件项目
	* @return void
	*/
    public void addFolderItem(FolderItem folderItem) {
        folderItemList.add(folderItem);
    }

    /** 
	* @Title getFolderItem
	* @Description 根据文件项目名返回文件项目
	* @return FolderItem
	*/
    public FolderItem getFolderItem(String name) {
        for(FolderItem folderItem :folderItemList) {
            if(folderItem.getName() == name) {
                return folderItem;
            }
        }
        return null;
    }

    /** 
	* @Title getNumberOfFolderItems
	* @Description 遍历该Folder树的所有子孙FolderItem节点，计算其包含的文件夹和文件的数目。
	* @return int
	*/
    public int getNumberOfFolderItems() {
        int number=0;
        Iterator<FolderItem> e = this.iterator();
        while(e.hasNext()) {
            number = number + 1;
        }
        return number;
    }

    /** 
	* @Title iterator
	* @Description 返回迭代器
	* @return Iterator<FolderItem>
	*/
    @Override
    public Iterator<FolderItem> iterator() {
        return folderItemList.iterator();
    }
}
