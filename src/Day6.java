/*public class day6 {
    static class car {
        String colour;
        String brand;
        int Speed;
        int fuel;
        car(){
            System.out.println("Constructor called");
        }

        car(String colour, String brand, int Speed){
            this.colour=colour;
            this.brand=brand;
            this.Speed=Speed;
        }
        void daycare(int Speed ){
            fuel+=Speed;
            this.Speed=Speed;
        }
        void Expense(int Expense){
            fuel-=Expense;
        }

        void Showfuel(){
            System.out.println("Your fuel is : "+fuel);
        }

        void PrintDetails(){
            System.out.println("colour:"+colour);
            System.out.println("speed:"+Speed);
            System.out.println("fuel:"+fuel);
        }
    }
    public static void main(String[] args) {
        car car = new car("black","BMW",50000);
        car.daycare(50000);
        car.PrintDetails();
        car.Showfuel();
        car.Expense(1800);
        car.Showfuel();
        }
   }
 */
public class Day6 {
    static class Student {
        String name, dept;
        int regNo;
        int maths, physics, chemistry;

        Student(String n, int r, String d) {
            name = n;
            regNo = r;
            dept = d;
        }

        int getMaths() {
            return maths;
        }

        int getPhysics() {
            return physics;
        }

        int getChemistry() {
            return chemistry;
        }

        void setMaths(int m) {
            maths = m;
        }

        void setPhysics(int p) {
            physics = p;
        }

        void setChemistry(int c) {
            chemistry = c;
        }

        void updateMarks(int m) {
            maths = m;
        }

        void updateMarks(int m, int p) {
            maths = m;
            physics = p;
        }

        void updateMarks(int m, int p, int c) {
            maths = m;
            physics = p;
            chemistry = c;
        }

        void show() {
            System.out.println(name + " " + regNo + " " + dept);
            System.out.println(maths + " " + physics + " " + chemistry);
            System.out.println("------------");
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("poorani", 101, "ai");
        Student s2 = new Student("surya", 102, "cs");
        Student s3 = new Student("suthaa", 103, "msc");
        s1.updateMarks(80, 85, 90);
        s2.setMaths(70);
        s2.setPhysics(99);
        s2.setChemistry(65);
        s3.updateMarks(88);
        s1.show();
        s2.show();
        s3.show();
    }
}

