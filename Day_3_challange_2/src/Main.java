//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args){
        Trainer Andrew = makeTrainer("Andrew", new String[] {"python", "java"});
        Trainer Sharj = makeTrainer("Sharj", new String[] {"Css", "react"});
        Trainer Harris = makeTrainer("Harris", new String[] {"java", "keyboards"});
        Course PythonForDummies = makeCourse("Python for dummies", 5, new String[] {"python"});
        System.out.println(AllTrainers.postTrainers());

    }
    public static Trainer makeTrainer(String name, String[] skills) {
        Trainer tempName = new Trainer(name, skills);
        AllTrainers.allTrainers(tempName);
        return tempName;
    }
    public static Course makeCourse(String title, int duration, String[] skills) {
        Course tempName = new Course(title, duration, skills);
        return tempName;
    }
    public static Trainer areQualified(Course course) {
//        for (Trainer trainer : AllTrainers.allTrainers){
//            if (trainer.skills ) // check if course skills are a subset of trainer skills
//        }
        return null;
    }
}
