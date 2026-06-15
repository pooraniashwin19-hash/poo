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
/*public class class8{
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
*/
public class class8 {
    sealed interface LoginResult
            permits LoginSuccess, LoginFailure, LoginLoading {
    }

    record LoginSuccess(String time) implements LoginResult {
    }

    record LoginFailure(String reason) implements LoginResult {
    }

    record LoginLoading(String expectedTime) implements LoginResult {
    }

    static void handleLogin(LoginResult result) {
        switch (result) {
            case LoginSuccess success ->
                    System.out.println("Login Success at: " + success.time());

            case LoginFailure failure ->
                    System.out.println("Login Failure because of: " + failure.reason());

            case LoginLoading loading ->
                    System.out.println("Login Loading, " + loading.expectedTime());
        }
    }

    public static void main(String[] args) {

        LoginResult loginSuccess =
                new LoginSuccess("2026-06-13 03:03:10");

        LoginResult loginFailure =
                new LoginFailure("Invalid Username or Password");

        LoginResult loginLoading =
                new LoginLoading("Check after 5 hours");

        handleLogin(loginSuccess);
        handleLogin(loginFailure);
        handleLogin(loginLoading);
    }
}
