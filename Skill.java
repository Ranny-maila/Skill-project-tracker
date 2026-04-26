public class Skill {
    String name;
    String level;

    public Skill(String name, String level) {
        this.name = name;
        this.level = level;
    }

    public void displaySkill() {
        System.out.println("Skill: " + name + " | Level: " + level);
    }
}
