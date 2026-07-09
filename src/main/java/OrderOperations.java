import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.List;

public class OrderOperations {

    String baseUrl = "https://qa-scooter.education-services.ru/api/v1";

    @Step("Send Create Order request to /orders")
    public Response sendCreateOrderRequest(Order order){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(order)
                .when()
                .post(baseUrl + "/orders");
    }

    @Step("Verify status code")
    public void checkStatusCode(Response response, int statusCode){
        response.then().assertThat().statusCode(statusCode);
    }

    @Step("Verify success creation order response body")
    public void checkSuccessOrderCreationResponse(Response response){
        response.then().assertThat().body("track", notNullValue());
    }

    @Step("Send GET Orders request to /orders")
    public Response sendGetOrdersRequest(){
        return given()
                .header("Content-type", "application/json")
                .when()
                .get(baseUrl + "/orders");
    }

    @Step("Verify Get orders response body")
    public void checkSuccessGetOrdersResponse(Response response){
        response.then().assertThat().body("orders", isA(List.class));
    }

    @Step("Accept order request")
    public Response sendAcceptOrderRequest(int orderId, int courierId) {
        return given()
                .header("Content-type", "application/json")
                .and()
                .queryParam("courierId", courierId)
                .put(baseUrl + "/orders/accept/" + orderId);
    }

    @Step("Accept order without orderId")
    public Response sendAcceptOrderRequestWithoutId(int courierId){
        return given()
                .header("Content-type", "application/json")
                .and()
                .queryParam("courierId", courierId)
                .put(baseUrl + "/orders/accept/");
    }

    @Step("Accept order without courierId")
    public Response sendAcceptOrderRequestWithoutCourierId(int orderId) {
        return given()
                .header("Content-type", "application/json")
                .and()
                .put(baseUrl + "/orders/accept/" + orderId);
    }

    @Step("Verify success order acceptance response body")
    public void checkSuccessOrderAcceptanceResponse(Response response, boolean result){
        response.then().assertThat().body("ok",equalTo(result));
    }

    @Step("Send Get order request to /orders/track")
    public Response sendGetOrderRequest(int track) {
        return given()
                .header("Content-type", "application/json")
                .and()
                .queryParam("t", track)
                .get(baseUrl + "/orders/track");
    }

    @Step("Verify success getting order response body")
    public void checkSuccessGetOrderResponse(Response response){
        response.then().assertThat().body("order.id", notNullValue());
    }

    @Step("Send Get order request to /orders/track without track")
    public Response sendGetOrderWithoutTrackRequest() {
        return given()
                .header("Content-type", "application/json")
                .and()
                .get(baseUrl + "/orders/track");
    }

    @Step("Verify error getting order response body")
    public void checkErrorOrderResponse(Response response, String message){
        response.then().assertThat().body("message", equalTo(message));
    }
}
