import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AcceptOrderTest {
    OrderOperations orderOperations = new OrderOperations();
    CourierOperations courierOperations = new CourierOperations();
    private int courierId;
    private int orderId;
    private int track;

    @BeforeEach
    public void removeCourierId() {
        courierId = 0;
    }

    @Test
    @DisplayName("Check successful order acceptance")
    public void sendAcceptOrderRequestAndCheckResponse() {
        Courier courier = new Courier("Accept1", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("Accept1", "qwer123");
        Order order = new Order("OrderToAccept1",
                "Accept1",
                "addr1",
                "metro1",
                "phone1",
                1,
                "01.01.2027",
                "Order for acceptance test",
                new String[]{});

        courierOperations.sendCreateCourierRequest(courier);
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierId = loginResponse.then().extract().path("id");
        Response orderCreationResponse = orderOperations.sendCreateOrderRequest(order);
        track = orderCreationResponse.then().extract().path("track");
        Response getOrderResponse = orderOperations.sendGetOrderRequest(track);
        orderId = getOrderResponse.then().extract().path("order.id");

        Response acceptOrderResponse = orderOperations.sendAcceptOrderRequest(orderId, courierId);
        orderOperations.checkSuccessOrderAcceptanceResponse(acceptOrderResponse, true);
    }

    @Test
    @DisplayName("Check order acceptance without courierId")
    public void sendAcceptOrderRequestWithoutCourierIdAndCheckResponse() {
        Order order = new Order("NoCourierIdOrder1",
                "Accept2",
                "addr1",
                "metro1",
                "phone1",
                1,
                "01.01.2027",
                "Order for testing acceptance without courierId",
                new String[]{});

        Response orderCreationResponse = orderOperations.sendCreateOrderRequest(order);
        track = orderCreationResponse.then().extract().path("track");
        Response getOrderResponse = orderOperations.sendGetOrderRequest(track);
        orderId = getOrderResponse.then().extract().path("order.id");

        Response acceptOrderWithoutCourierIdResponse = orderOperations.sendAcceptOrderRequestWithoutCourierId(orderId);
        orderOperations.checkStatusCode(acceptOrderWithoutCourierIdResponse, 400);
        orderOperations.checkErrorOrderResponse(acceptOrderWithoutCourierIdResponse, "Недостаточно данных для поиска");
    }

    @Test
    @DisplayName("Check order acceptance with non-existing courierId")
    public void sendAcceptOrderRequestWithNonExistingCourierIdAndCheckResponse() {
        Order order = new Order("NonExistingCourierIdOrder1",
                "Accept3",
                "addr1",
                "metro1",
                "phone1",
                1,
                "01.01.2027",
                "Order for testing acceptance with non-existing courierId",
                new String[]{});

        Response orderCreationResponse = orderOperations.sendCreateOrderRequest(order);
        track = orderCreationResponse.then().extract().path("track");
        Response getOrderResponse = orderOperations.sendGetOrderRequest(track);
        orderId = getOrderResponse.then().extract().path("order.id");

        Response acceptOrderWithoutCourierIdResponse = orderOperations.sendAcceptOrderRequest(orderId, -1);
        orderOperations.checkStatusCode(acceptOrderWithoutCourierIdResponse, 404);
        orderOperations.checkErrorOrderResponse(acceptOrderWithoutCourierIdResponse, "Курьера с таким id не существует");
    }

    @Test
    @DisplayName("Check order acceptance without orderId")
    public void sendAcceptOrderRequestWithoutOrderIdAndCheckResponse() {
        Courier courier = new Courier("CourierNoOrderId1", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("CourierNoOrderId1", "qwer123");
        Order order = new Order("NoOrderId1",
                "Accept4",
                "addr1",
                "metro1",
                "phone1",
                1,
                "01.01.2027",
                "Order for testing acceptance without orderId",
                new String[]{});

        courierOperations.sendCreateCourierRequest(courier);
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierId = loginResponse.then().extract().path("id");
        Response orderCreationResponse = orderOperations.sendCreateOrderRequest(order);
        track = orderCreationResponse.then().extract().path("track");
        Response getOrderResponse = orderOperations.sendGetOrderRequest(track);
        orderId = getOrderResponse.then().extract().path("order.id");

        Response acceptOrderWithoutOrderIdResponse = orderOperations.sendAcceptOrderRequestWithoutId(courierId);
        orderOperations.checkStatusCode(acceptOrderWithoutOrderIdResponse, 400);
        orderOperations.checkErrorOrderResponse(acceptOrderWithoutOrderIdResponse, "Недостаточно данных для поиска");
    }

    @Test
    @DisplayName("Check order acceptance with non-existing orderId")
    public void sendAcceptOrderRequestWithNonExistingOrderIdAndCheckResponse() {
        Courier courier = new Courier("CourierNonExistingOrderId1", "qwer123", "And1");
        CourierLogin courierLogin = new CourierLogin("CourierNonExistingOrderId1", "qwer123");

        courierOperations.sendCreateCourierRequest(courier);
        Response loginResponse = courierOperations.sendLoginCourierRequest(courierLogin);
        courierId = loginResponse.then().extract().path("id");

        Response acceptOrderWithNonExistingOrderIdResponse = orderOperations.sendAcceptOrderRequest(-1, courierId);
        orderOperations.checkStatusCode(acceptOrderWithNonExistingOrderIdResponse, 404);
        orderOperations.checkErrorOrderResponse(acceptOrderWithNonExistingOrderIdResponse, "Заказа с таким id не существует");
    }

    @AfterEach
    public void tearDown() {
        if (courierId > 0) {
            courierOperations.sendDeleteCourierRequest(courierId);
            courierId = 0;
        }
    }
}
