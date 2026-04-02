public class AssignmentSheet extends CourseMaterial{

    private int marks;

    public AssignmentSheet(String topic, double fileSize, int marks) {
        super(topic, fileSize);
        this.marks = marks;
    }

    @Override
    void openMaterial() {
        System.out.println("Opening Assignment");
    }

    @Override
    void showUsage() {
        System.out.println("This is used for writing");
    }

    @Override
    public String toString() {
        return "AssignmentSheet | Topic=" + topic + ", Size=" + fileSize + ", Marks=" + marks + "| ";

    }
}
