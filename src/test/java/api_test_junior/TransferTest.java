package api_test_junior;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;

public class TransferTest {


    @BeforeAll
    public static void setUpRestAssured(){
        RestAssured.filters(List.of(new RequestLoggingFilter(),new ResponseLoggingFilter()));
    }

    public static Stream<Arguments> possitiveData () {
        return Stream.of(
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,0.01,"message","Transfer successful"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,0.02,"message","Transfer successful"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,10000,"message","Transfer successful"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,9999.99,"message","Transfer successful"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user1ProfileId2,4999.980000000001,"message","Transfer successful")
        );
    }

    public static Stream<Arguments> negativeData() {
        return Stream.of(
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,0.001,"Transfer amount must be at least 0.01"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,0.0,"Transfer amount must be at least 0.01"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,-1.0,"Transfer amount must be at least 0.01"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,10000.01,"Transfer amount cannot exceed 10000"),
                Arguments.of(TestDataTransfer.user1ProfileId,TestDataTransfer.user2ProfileId,9999,"Invalid transfer: insufficient funds or invalid accounts"),
                Arguments.of(TestDataTransfer.user1ProfileId,999,1,"Invalid transfer: insufficient funds or invalid accounts")
        );
    }



    @MethodSource("possitiveData")
    @ParameterizedTest
    public void positiveTest(int senderAccountId, int receiverAccountId,double amount,String bodyKey, String bodyValue){
        String requestBody = String.format(
                """
                {
                "senderAccountId": %s,
                "receiverAccountId": %s,
                "amount": %s
                }
                """, senderAccountId , receiverAccountId , amount);
        given()
                .header("Authorization", TestDataTransfer.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .post("http://localhost:4111/api/v1/accounts/transfer")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_OK)
                .body(bodyKey, Matchers.containsString(bodyValue));

    }

    @MethodSource("negativeData")
    @ParameterizedTest
    public void negativeTest(int senderAccountId, int receiverAccountId,double amount,String bodyValue){
        String requestBody = String.format(
                """
                {
                "senderAccountId": %s,
                "receiverAccountId": %s,
                "amount": %s
                }
                """, senderAccountId , receiverAccountId , amount);
        given()
                .header("Authorization", TestDataTransfer.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .post("http://localhost:4111/api/v1/accounts/transfer")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body(Matchers.containsString(bodyValue));

    }



}
