public class PE_activity extends Activity{
    private String ball;
    public PE_activity(String name,int teamMaxnum,String ball) {
        super(name,teamMaxnum);
        this.ball = ball;
    }

    public String getBall() {
        return ball;
    }
}
