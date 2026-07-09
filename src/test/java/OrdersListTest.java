import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class OrdersListTest {
    OrderOperations orderOperations = new OrderOperations();

    @Test
    @DisplayName("Check receiving orders list")
    public void sendGetOrdersRequestAndCheckResponse() {

        Response getOrdersResponse = orderOperations.sendGetOrdersRequest();
        orderOperations.checkStatusCode(getOrdersResponse, 200);
        orderOperations.checkSuccessGetOrdersResponse(getOrdersResponse);

    }
}