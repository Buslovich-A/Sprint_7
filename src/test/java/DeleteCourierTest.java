import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DeleteCourierTest {
    CourierOperations courierOperations = new CourierOperations();
    private int courierId;

    @BeforeEach
    public void removeCourierId() {
        courierId = 0;
    }

    @Test
    @DisplayName("Check successful courier deletion")
    public void deleteCourierAndCheckResponse() {
        Courier courier = new Courier("Deleted1", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("Deleted1", "qwer123");

        courierOperations.sendCreateCourierRequest(courier);
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierId = loginResponse.then().extract().path("id");
        Response deleteResponse = courierOperations.sendDeleteCourierRequest(courierId);
        courierOperations.checkSuccessCreationResponse(deleteResponse, true);
        courierId = 0;
    }

    @Test
    @DisplayName("Check not-existing courier deletion")
    public void deleteCourierWithNotExistingIdAndCheckResponse() {

        Response deleteResponse = courierOperations.sendDeleteCourierRequest(999999);
        courierOperations.checkStatusCode(deleteResponse, 404);
        courierOperations.checkErrorResponseBody(deleteResponse, "Курьера с таким id нет");
    }

    @Test
    @DisplayName("Check courier deletion without ID")
    public void deleteCourierWithoutIdAndCheckResponse() {

        Response deleteResponse = courierOperations.sendDeleteCourierRequestWithoutId();
        courierOperations.checkStatusCode(deleteResponse, 400);
        courierOperations.checkErrorResponseBody(deleteResponse, "Недостаточно данных для удаления курьера");
    }

    @AfterEach
    public void tearDown() {
        if (courierId > 0) {
            courierOperations.sendDeleteCourierRequest(courierId);
            courierId = 0;
        }
    }
}