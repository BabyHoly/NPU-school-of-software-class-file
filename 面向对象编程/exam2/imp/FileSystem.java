package imp;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/** 
 * @ClassName FileSystem
 * @author 吕昊临
 * @Description 文件管理系统
 * @date 2023年11月18日
 * @version 1.0.0 
 */
public class FileSystem {
    
    private ArrayList<FolderItem> folderItemList;

    public FileSystem() {
        this.folderItemList = new ArrayList<>();
    }

    /** 
	* @Title loadFolderItemFromFile
	* @Description 读取文件中的字符串并将其转成folderItem两个子类之一，添加到folderItemList中
	* @return void
	*/ 
    public void loadFolderItemFromFile() {
        try(BufferedReader br = new BufferedReader(new InputStreamReader(FileSystem.class.getResourceAsStream("folderItem.dat")))) {

            String str = br.readLine();
            while(str != null) {
                if(!str.equals("")) {
                    String[] strArray = str.split("_");
                    for(int i = 0;i < strArray.length;i++) {
                        if(strArray[i].equals("File")) {
                            String path = strArray[++i];
                            String name = strArray[++i];
                            String ownerid = strArray[++i];
                            String ownername = strArray[++i];
                            String extension = strArray[++i];
                            Owner owner = new Owner(ownerid,ownername);
                            File file = new File(name,path,owner,extension);
                            folderItemList.add(file);
                        }
                        else if(strArray[i].equals("Folder")) {
                            String path = strArray[++i];
                            String name = strArray[++i];
                            String ownerid = strArray[++i];
                            String ownername = strArray[++i];
                            Owner owner = new Owner(ownerid,ownername);
                            Folder folder = new Folder(name,path,owner);
                            folderItemList.add(folder);
                        }
                    }
                }
                str = br.readLine();
            }
        } catch(IOException e) {
            e.printStackTrace();
        };
        System.out.println("文件读取成功");
    }

    /** 
	* @Title displayFolderItemInfo
	* @Description 展示folderItemList中的文件项目信息
	* @return void
	*/ 
    public void displayFolderItemInfo() {
        for(FolderItem folderItem:folderItemList) {
            if(folderItem instanceof File) {
                File file = (File)folderItem;
                String info = "文件路径:" + file.getPath() + " " + "文件名:" + file.getName() + " " + "ownerid:" + file.getOwner().getID() + " " + "ownername:" + file.getOwner().getName() + " " + "扩展名：" + file.getExtension();
                System.out.println(info);
                
            }
            else if(folderItem instanceof Folder) {
                Folder folder = (Folder)folderItem;
                String info = "文件夹路径:" + folder.getPath() + " " + "文件夹名:" + folder.getName() + " " + "ownerid:" + folder.getOwner().getID() + " " + "ownername:" + folder.getOwner().getName();
                System.out.println(info);
            }
            
        }
    }
}
