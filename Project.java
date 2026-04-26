public class Project {
    String title;
    String status;

    public Project(String title, String status) {
        this.title = title;
        this.status = status;
    }

    public void displayProject() {
        System.out.println("Project: " + title + " | Status: " + status);
    }
}
