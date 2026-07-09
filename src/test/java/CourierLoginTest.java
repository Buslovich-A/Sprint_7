import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CourierLoginTest {

    CourierOperations courierOperations = new CourierOperations();
    private int courierId;

    @BeforeEach
    public void removeCourierId() {
        courierId = 0;
    }

    @Test
    @DisplayName("Check successful login")
    public void loginCourierAndCheckResponse(){
        Courier courier = new Courier("LoginBus1", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("LoginBus1", "qwer123");

        courierOperations.sendCreateCourierRequest(courier);
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierOperations.checkStatusCode(loginResponse, 200);
        courierOperations.checkSuccessLoginResponse(loginResponse);
        courierId = loginResponse.then().extract().path("id");
    }

    @Test
    @DisplayName("Check incorrect login")
    public void sendIncorrectLoginAndCheckResponse(){
        CourierLogin courierLogin = new CourierLogin("test333", "qwer123");

        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierOperations.checkStatusCode(loginResponse, 404);
        courierOperations.checkErrorResponseBody(loginResponse, "Учетная запись не найдена");
    }

    @Test
    @DisplayName("Check incorrect password")
    public void sendIncorrectPasswordAndCheckResponse(){
        Courier courier = new Courier("LoginBus2", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("LoginBus2", "test333");

        courierOperations.sendCreateCourierRequest(courier);
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierOperations.checkStatusCode(loginResponse, 404);
        courierOperations.checkErrorResponseBody(loginResponse, "Учетная запись не найдена");
        courierLogin.setPassword("qwer123");
        loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierId = loginResponse.then().extract().path("id");
    }

    @Test
    @DisplayName("Check login without login")
    public void sendLoginRequestWithoutLoginAndCheckResponse(){
        CourierLogin courierLogin = new CourierLogin();
        courierLogin.setPassword("qwer123");

        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierOperations.checkStatusCode(loginResponse, 400);
        courierOperations.checkErrorResponseBody(loginResponse, "Недостаточно данных для входа");
    }

    @Test
    @DisplayName("Check login without password")
    public void sendLoginRequestWithoutPasswordAndCheckResponse(){
        CourierLogin courierLogin = new CourierLogin();
        courierLogin.setLogin("LoginBus3");

        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierOperations.checkStatusCode(loginResponse, 400);
        courierOperations.checkErrorResponseBody(loginResponse, "Недостаточно данных для входа");
    }

    @AfterEach
    public void tearDown() {
        if (courierId > 0) {
            courierOperations.sendDeleteCourierRequest(courierId);
            courierId = 0;
        }
    }
}