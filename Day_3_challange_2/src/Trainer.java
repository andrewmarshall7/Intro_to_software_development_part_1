public class Trainer {
    String name;
    String[] skills;
    boolean busy = false;
    public Trainer(String name, String[] skills){
        this.name =name;
        this.skills = skills;
        this.busy = busy;
    }
    public String getTrainerDetails() {
        String skillList = "";
        for (int s = 0; s < skills.length; s++) {
            skillList += skills[s];
            if (s< (skills.length-1)) {
                skillList += ", ";
            }
            else if (s == skills.length-1) {
                skillList += ".";
            }
        }
        String trainerDeets = "Trainer: " + name + "\n Skills: " + skillList + "\n Busy: " + busy;
        return trainerDeets;
    }
}
