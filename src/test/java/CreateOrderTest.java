import io.restassured.response.Response;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class CreateOrderTest {

    OrderOperations orderOperations = new OrderOperations();

    private static Stream<Arguments> provideOrderFormTestData() {
        return Stream.of(
                Arguments.of("OrderWithoutColors", "LastOrderName1", "addr1", "metro1", "phone1", 1, "01.01.2027", "comment1", new String[]{}),
                Arguments.of("OrderWithBlack", "LastOrderName2", "addr2", "metro2", "phone2", 2, "02.02.2027", "comment2", new String[]{"BLACK"}),
                Arguments.of("OrderWithGrey", "LastOrderName3", "addr3", "metro3", "phone3", 3, "03.03.2027", "comment3", new String[]{"GREY"}),
                Arguments.of("OrderWithBlackAndGrey", "LastOrderName4", "addr4", "metro4", "phone4", 4, "04.04.2027", "comment4", new String[]{"BLACK", "GREY"})
        );
    }

    @ParameterizedTest
    @DisplayName("Check successful order creation with different colors")
    @MethodSource("provideOrderFormTestData")
    public void createNewOrderAndCheckResponse(String firstName, String lastName, String address, String metroStation, String phone, int rentTime, String deliveryDate, String comment, String[] color) {
        Order order = new Order(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
        Response createOrderResponse = orderOperations.sendCreateOrderRequest(order);
        orderOperations.checkStatusCode(createOrderResponse, 201);
        orderOperations.checkSuccessOrderCreationResponse(createOrderResponse);

    }
}