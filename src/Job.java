public class Job {
    private String title;
    private int id;

    public Job(String title, int id) {
        this.title = title;
        this.id = id;
    }

    public String getTitle() { return title; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return "Job{" + "title='" + title + '\'' + ", id=" + id + '}';
    }
}
