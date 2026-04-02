public class MainClass {
    public static void main(String[] args) {

        CourseMaterial m1 = new LectureNotes("DSA", 3.5, 35);
        CourseMaterial m2 = new AssignmentSheet("OOP", 4.9, 50);
        CourseMaterial m3 = new QuizFile("OS", 1.2, 20);

        System.out.println("\nBefore Modification:\n");


        CourseMaterial[] materialsList = {m1, m2, m3};
        for (CourseMaterial temp : materialsList) {
            temp.showBasicInfo();
        }
        System.out.println();
        for (CourseMaterial temp : materialsList) {
            System.out.println(temp);
            temp.openMaterial();
            temp.showUsage();
            System.out.println();
        }
        for (CourseMaterial temp : materialsList) {
            if (temp instanceof LectureNotes){
                ((LectureNotes)temp).setPages(20);
            }
        }

        for (CourseMaterial temp : materialsList) {
            if (temp instanceof QuizFile && ((QuizFile) temp).getTimeLimit() < 30) {
                ((QuizFile) temp).setTimeLimit(30);
            }
        }
        System.out.println("\nAfter Modification:\n");

        for (CourseMaterial temp : materialsList) {
            System.out.println(temp);
        }

        }
}
