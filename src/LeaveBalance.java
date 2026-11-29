public class LeaveBalance {
    private int totalLeave;
    private int usedLeave;

    public LeaveBalance(int totalLeave, int usedLeave) {
        this.totalLeave = totalLeave;
        this.usedLeave = usedLeave;
    }

    public int getRemainingLeave(){
        return totalLeave - usedLeave;

    }

    public boolean useLeave(int days) {
        if ( days <= 0) {
            return false;
        }
        if (getRemainingLeave() < days) {
            return false;
        }
        else {
            usedLeave += days;
            return true;
        }

    }

    public String getLeaveInfo(){
        return "총연차: " + totalLeave + "  사용 연차: " + usedLeave + "  잔여 연차: " + getRemainingLeave();

    }

}
