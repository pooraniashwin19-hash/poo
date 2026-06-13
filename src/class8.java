/**
 *
 */
/*import java.util.concurrent.Callable;

public class class8 {
    record CourseRecord(String department, String section) {

    }

    static void main() {
        CourseRecord CourseRecord = new CourseRecord("AI", "A");
        System.out.println(CourseRecord.department());
        System.out.println(CourseRecord.section());
    }
}
*/
public class class8{
    enum LANGUAGE{
        TN("Tamil"),
        EN("English"),
        GR("Germen"),
        JP("Japanse");
        String description;
        LANGUAGE(String description) {
            this.description = description;
        }
        }
        static void main() {
            System.out.println(LANGUAGE.TN.description);
            System.out.println(LANGUAGE.EN.description);
            System.out.println(LANGUAGE.GR.description);
            System.out.println(LANGUAGE.JP.description);
        }
    }
