abstract class CourseMaterial {

    protected String topic;
    protected double fileSize;

    public CourseMaterial(String topic, double fileSize) {
        this.topic = topic;
        this.fileSize = fileSize;
    }
    abstract void showUsage();
    abstract void openMaterial();

    void showBasicInfo() {
        System.out.println("Topic: " + topic + ", File Size: " + fileSize + "MB");
    }
    void download() {
        System.out.println("Downloading the material...");
    }

    final void rules(){
        System.out.println("This is final");
    }

}
