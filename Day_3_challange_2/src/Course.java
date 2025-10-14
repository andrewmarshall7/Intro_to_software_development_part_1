public class Course {
    String title;
    int duration;
    String[] skills;
    public Course (String title, int duration, String[] skills){
        this.title = title;
        this.duration = duration;
        this.skills = skills;
    }
    public String getCourseDetails() {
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
        String trainerDeets = "Title: " + title + "\n Skills: " + skillList + "\n Days: " + duration;
        return trainerDeets;
    }
}
