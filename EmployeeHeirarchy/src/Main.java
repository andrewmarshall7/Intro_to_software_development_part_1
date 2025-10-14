public class Main{
    public static void main(String[] args){
        Manager man = new Manager("andrew", "apprentice");
        Employee emp = new Employee("George", "dev");
        SkilledWorker skemp = new SkilledWorker("Sharj", "react dev");
        skemp.addSkill("react");
        skemp.addSkill("java");
        man.addEmployee(emp);
        man.addEmployee(skemp);
        Manager bigman = new Manager("Dunc", "boss");

        bigman.addEmployee(man);
        System.out.println(bigman.getInfo());
    }
}