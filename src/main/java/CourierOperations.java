import io.restassured.response.Response;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierOperations {

    String baseUrl = "https://qa-scooter.education-services.ru/api/v1";

    @Step("Send POST request to /courier")
    public Response sendCreateCourierRequest(Courier courier){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(courier)
                .when()
                .post(baseUrl + "/courier");
    }

    @Step("Verify status code")
    public void checkStatusCode(Response response, int statusCode){
        response.then().assertThat().statusCode(statusCode);
    }

    @Step("Verify success response body upon creation")
    public void checkSuccessCreationResponse(Response response, boolean result){
        response.then().assertThat().body("ok",equalTo(result));
    }

    @Step("Verify success response body upon login")
    public void checkSuccessLoginResponse(Response response){
        response.then().assertThat().body("id", notNullValue());
    }

    @Step("Verify Bad Request response body")
    public void checkErrorResponseBody(Response response, String message){
        response.then().assertThat().body("message",equalTo(message));
    }

    @Step("Send request to /courier/login")
    public Response sendLoginCourierRequest(CourierLogin courierLogin){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(courierLogin)
                .when()
                .post(baseUrl + "/courier/login");
    }

    @Step("Send DELETE request to /courier/:id")
    public Response sendDeleteCourierRequest(int courierId){
        return given()
                .header("Content-type", "application/json")
                .when()
                .delete(baseUrl + "/courier/" + courierId);
    }

    @Step("Send DELETE request to /courier/ without id")
    public Response sendDeleteCourierRequestWithoutId(){
        return given()
                .header("Content-type", "application/json")
                .when()
                .delete(baseUrl + "/courier/");
    }
}