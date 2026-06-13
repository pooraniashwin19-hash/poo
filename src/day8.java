public class day8{                                                                                                                                                                                                                                                 abstract class Employee {
    String name;
    int id;
    int salary;

    abstract void solveProblems();

    void work() {
        System.out.println(name + " is working");
    }
}

class BankEmployee extends Employee {
    void solveProblems() {
        System.out.println("Solves bank problems");
    }
}

class CheckingEmployee extends Employee {
    void solveProblems() {
        System.out.println("Solves checking problems");
    }
}

public class Main {
    public static void main(String[] args) {

        BankEmployee b = new BankEmployee();
        b.name = "Arun";
        b.work();
        b.solveProblems();

        CheckingEmployee c = new CheckingEmployee();
        c.name = "Ravi";
        c.work();
        c.solveProblems();
    }
}
