public class Grades {
    public String getGrade(int mark) {
        String Grade = "";
        if (mark < 50) {
            Grade = "fail";
        }
        else if (mark < 60) {
            Grade = "pass";
        }
        else if (mark < 70) {
            Grade = "merrit";
        }
        else if (mark <= 100) {
            Grade = "distinction";
        }
        else{
            Grade = "Invalid";
        }
        return Grade;
    }
}