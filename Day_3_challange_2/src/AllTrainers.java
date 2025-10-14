public class AllTrainers {
    static int numTrainers = 0;
    static String listTrainers = "";
    static Trainer[] allTrainers = new Trainer[10];

    public static void allTrainers(Trainer trainer) {
        allTrainers[numTrainers++] = trainer;
    }

    public static String postTrainers() {
        for (Trainer trainer : allTrainers) {
            if (trainer != null) {
                listTrainers += " " + trainer.name;
            }
        }
        return listTrainers;
    }
}
