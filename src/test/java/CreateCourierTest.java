import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class CreateCourierTest {

    CourierOperations courierOperations = new CourierOperations();
    private int courierId;

    @BeforeEach
    public void removeCourierId() {
        courierId = 0;
    }

    @Test
    @DisplayName("Check successful courier creation")
    public void createNewCourierAndCheckResponse(){
        Courier courier = new Courier("Created1", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("Created1", "qwer123");

        Response createResponse = courierOperations.sendCreateCourierRequest(courier);
        courierOperations.checkStatusCode(createResponse, 201);
        courierOperations.checkSuccessCreationResponse(createResponse, true);
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierId = loginResponse.then().extract().path("id");
    }

    @Test
    @DisplayName("Check creation of duplicated courier")
    public void createDuplicatedCourierAndCheckResponse(){
        Courier courier = new Courier("BusDuplicate", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("BusDuplicate", "qwer123");

        courierOperations.sendCreateCourierRequest(courier);
        Response createResponse = courierOperations.sendCreateCourierRequest(courier);
        courierOperations.checkStatusCode(createResponse, 409);
        courierOperations.checkErrorResponseBody(createResponse, "Этот логин уже используется");
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierId = loginResponse.then().extract().path("id");
    }

    @Test
    @DisplayName("Check courier creation without login property")
    public void createCourierWithoutLoginAndCheckResponse(){
        Courier courier = new Courier();
        courier.setPassword("qwer123");
        courier.setFirstName("And1");

        Response createResponse = courierOperations.sendCreateCourierRequest(courier);
        courierOperations.checkStatusCode(createResponse, 400);
        courierOperations.checkErrorResponseBody(createResponse, "Недостаточно данных для создания учетной записи");
    }

    @Test
    @DisplayName("Check courier creation without password property")
    public void createCourierWithoutPasswordAndCheckResponse(){
        Courier courier = new Courier();
        courier.setLogin("BusNoPassword");
        courier.setFirstName("And1");

        Response createResponse = courierOperations.sendCreateCourierRequest(courier);
        courierOperations.checkStatusCode(createResponse, 400);
        courierOperations.checkErrorResponseBody(createResponse, "Недостаточно данных для создания учетной записи");
    }

    @Test
    @DisplayName("Check courier creation without firstName property")
    public void createCourierWithoutFirstNameAndCheckResponse(){
        Courier courier = new Courier();
        courier.setLogin("BusNoFirstName");
        courier.setPassword("qwer123");

        Response createResponse = courierOperations.sendCreateCourierRequest(courier);
        courierOperations.checkStatusCode(createResponse, 400);
        courierOperations.checkErrorResponseBody(createResponse, "Недостаточно данных для создания учетной записи");
    }

    @AfterEach
    public void tearDown() {
        if (courierId > 0) {
            courierOperations.sendDeleteCourierRequest(courierId);
            courierId = 0;
        }
    }
}