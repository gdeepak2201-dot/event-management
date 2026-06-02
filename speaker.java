public class speaker {
    private int speakid;
    private boolean availablity;

    public speaker(int speakid, boolean availablity) {
        this.speakid = speakid;
        this.availablity = availablity;
    }

    public int getSpeakid() {
        return speakid;
    }

    public boolean isAvailablity() {
        return availablity;
    }
}
