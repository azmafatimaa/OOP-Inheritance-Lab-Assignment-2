public class QuizFile extends CourseMaterial {



    private int timeLimit;

    public QuizFile(String topic, double fileSize, int timeLimit) {
        super(topic, fileSize);
        this.timeLimit = timeLimit;
    }
    public int getTimeLimit() {
        return timeLimit;
    }

    public void setTimeLimit(int timeLimit) {
        this.timeLimit = timeLimit;
    }

    @Override
    void showUsage() {
        System.out.println("This is used for conducting quizzes");

    }

    @Override
    void openMaterial() {
        System.out.println("Opening Quiz File");

    }

    @Override
    public String toString() {
        return "QuizFile | Topic=" + topic + ", Size=" + fileSize + ", Time=" + timeLimit + " mins | ";
    }
}
