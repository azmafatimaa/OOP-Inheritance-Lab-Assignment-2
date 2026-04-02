public class LectureNotes extends CourseMaterial{



    private int pages;

    public LectureNotes(String topic, double fileSize, int pages) {
        super(topic, fileSize);
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    @Override
    void openMaterial() {
        System.out.println("Opening Lecture Notes");

    }

    @Override
    void showUsage() {
        System.out.println("This  is used for Learning and Revision");
    }

    @Override
    public String toString() {
        return "LectureNotes | Topic=" + topic + ", Size=" + fileSize + ", Pages=" + pages + " |";
    }
}
