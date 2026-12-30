public class Data_todeleteandchange {//数据管理
    public void toDeleteChange(String id){
        for(User user:Database.getUsers()){
            if(user.getId().equals(id)){
                user.setIf_remain(false);
            }
        }
    }
}
