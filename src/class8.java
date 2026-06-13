import java.util.concurrent.Callable;

public class class8 {
    record CourseRecord(String dept, String section) {

    }

    static void main() {
        CourseRecord CourseRecord = new CourseRecord("AI", "A");
        System.out.println(CourseRecord.dept());
        System.out.println(CourseRecord.section());
    }
}
