public class Art_activity extends Activity{
    private String type;
    public Art_activity(String name,int teamMaxnum,String type) {
        super(name,teamMaxnum);
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
