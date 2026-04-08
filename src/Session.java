public class Session {

    private int minutes;
    private int distractions;
    private double score;

    public Session(int minutes, int distractions) {
        this.minutes = minutes;
        this.distractions = distractions;
    }

    public int getDistractions() {
        return distractions;
    }

    public void setScore(double score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Time: " + minutes + " mins | Distractions: " + distractions + " | Score: " + score;
    }
}