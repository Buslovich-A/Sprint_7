import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GetOrderTest {
    OrderOperations orderOperations = new OrderOperations();
    private int track;

    @Test
    @DisplayName("Check successful getting order")
    public void sendGetOrderRequestAndCheckResponse() {
        Order order = new Order("OrderToGet",
                "GetOrder",
                "addr1",
                "metro1",
                "phone1",
                1,
                "01.01.2027",
                "Order for getting by track",
                new String[]{});

        Response orderCreationResponse = orderOperations.sendCreateOrderRequest(order);
        track = orderCreationResponse.then().extract().path("track");

        Response getOrderResponse = orderOperations.sendGetOrderRequest(track);
        orderOperations.checkSuccessGetOrderResponse(getOrderResponse);
    }

    @Test
    @DisplayName("Check getting order without track")
    public void sendGetOrderRequestWithoutTrackAndCheckResponse() {
        Response getOrderWithoutTrackResponse = orderOperations.sendGetOrderWithoutTrackRequest();
        orderOperations.checkErrorOrderResponse(getOrderWithoutTrackResponse, "Недостаточно данных для поиска");
        orderOperations.checkStatusCode(getOrderWithoutTrackResponse, 400);
    }

    @Test
    @DisplayName("Check getting order with non-existing track")
    public void sendGetNonExistingOrderRequestAndCheckResponse() {
        Response getNonExistingOrderResponse = orderOperations.sendGetOrderRequest(0);
        orderOperations.checkErrorOrderResponse(getNonExistingOrderResponse, "Заказ не найден");
        orderOperations.checkStatusCode(getNonExistingOrderResponse, 404);
    }
}

