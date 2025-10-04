package HomeTask1;

public class Task {
    private String desc;
    private boolean done;


    public Task(String desc, boolean done) {
        this.desc = desc;
        this.done = done;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
