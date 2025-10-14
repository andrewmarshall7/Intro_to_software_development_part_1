import java.util.ArrayList;

public class SkilledWorker extends Employee{
    ArrayList<String> skills;

    public SkilledWorker(String name, String jobTitle ) {
        super(name, jobTitle);
        skills = new ArrayList<>();
    }
    public void addSkill(String skill) {
        skills.add(skill);
    }
    public String getInfo() {
        String basicInfo = super.getInfo();
        String skillInfo = "";
        for (String skill : skills) {
            skillInfo += skill + ", ";
        }
        return basicInfo + skillInfo;
    }
}
