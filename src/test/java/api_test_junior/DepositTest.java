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


public class DepositTest {

    @BeforeAll
    public static void setUpRestAssured(){
        RestAssured.filters(List.of(new RequestLoggingFilter(),new ResponseLoggingFilter()));
    }

    public static Stream<Arguments> possitiveData () {
        return Stream.of(
                Arguments.of(TestDataDeposit.user1ProfileId ,0.01,"balance",0.01),
                Arguments.of(TestDataDeposit.user1ProfileId ,5000,"balance",5000.01),
                Arguments.of(TestDataDeposit.user1ProfileId ,0.02,"balance",5000.030000000001),
                Arguments.of(TestDataDeposit.user1ProfileId ,4999.99,"balance",10000.02)

        );
    }

    public static Stream<Arguments> negativeData () {
        return Stream.of(
                Arguments.of(TestDataDeposit.user1ProfileId ,0.001,"Deposit amount must be at least 0.01"),
                Arguments.of(TestDataDeposit.user1ProfileId ,5000.01,"Deposit amount cannot exceed 5000"),
                Arguments.of(TestDataDeposit.user1ProfileId ,0,"Deposit amount must be at least 0.01"),
                Arguments.of(TestDataDeposit.user1ProfileId ,-1,"Deposit amount must be at least 0.01")

        );
    }

    public static Stream<Arguments> anotherAndNonExistent() {
        return Stream.of(
                Arguments.of(3,1,"Unauthorized access to account"),
                Arguments.of(10000,1,"Unauthorized access to account")
        );
    }

    @MethodSource("possitiveData")
    @ParameterizedTest
    public void positiveTest(int id, double balance,String amount, double amountBalance){
        String requestBody = String.format(
                """
                {
                "id": %s,
                "balance": %s
                }
                """, id , balance);
        given()
                .header("Authorization", TestDataDeposit.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .post("http://localhost:4111/api/v1/accounts/deposit")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_OK)
                .body(amount,Matchers.equalTo((float)amountBalance));

    }


    @MethodSource("negativeData")
    @ParameterizedTest
    public void negativeTest(int id,double balance, String textError){
        String requestBody = String.format(
                """
                {
                "id": %s,
                "balance": %s
                }
                """, id , balance);
        given()
                .header("Authorization", TestDataDeposit.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .post("http://localhost:4111/api/v1/accounts/deposit")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body(Matchers.containsString(textError));
    }


    //Депозит в чужой и в несуществующий аккаунт
    @MethodSource("anotherAndNonExistent")
    @ParameterizedTest
    public void depositanotheaccountAndNonExistentaccountTest(int id,double balance, String textError){
        String requestBody = String.format(
                """
                {
                "id": %s,
                "balance": %s
                }
                """, id , balance);
        given()
                .header("Authorization", TestDataDeposit.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .post("http://localhost:4111/api/v1/accounts/deposit")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_FORBIDDEN)
                .body(Matchers.containsString(textError));
    }

    // Тесты где Arguments.of(TestData.user1ProfileId ,0.02,"balance",5000.030000000001),Arguments.of(TestData.user1ProfileId ,4999.99,"balance",10000.02) - нужно уточнение как с ними поступить

}
