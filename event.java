public class event {
    private int eventid;
    private String category;
    private boolean availablity;

    public event(int eventid, String category) {
        this.eventid = eventid;
        this.category = category;

    }

    public int getEventid() {
        return eventid;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailablity() {
        return availablity;
    }
}
