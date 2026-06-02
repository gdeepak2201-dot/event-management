public class venue {
    private int venueid;
    private int capacity;

    public venue(int venueid, int capacity) {
        this.venueid = venueid;
        this.capacity = capacity;
    }

    public int getvenueid() {
        return venueid;
    }

    public int getcapacity() {
        return capacity;
    }

    public void setCapacity(){
        this.capacity =capacity-1;
    }
}
