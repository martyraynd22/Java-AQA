package api_test_junior;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;

public class UserProfileTest {
    @BeforeAll
    public static void setUpRestAssured(){
        RestAssured.filters(List.of(new RequestLoggingFilter(),new ResponseLoggingFilter()));
    }

    public static Stream<Arguments> invalidNames() {
        return Stream.of(
                Arguments.of("abc"),
                Arguments.of("abc  def"),
                Arguments.of("1 2"),
                Arguments.of("@# $%"),
                Arguments.of("   "),
                Arguments.of("Иван Иванов"),
                Arguments.of(""),
                Arguments.of("😀 🚀")
        );
    }

    @MethodSource("invalidNames")
    @ParameterizedTest
    public void updateProfileWithInvalidName(String name) {
        String requestBody = String.format(
                """
                {
                "name": \"%s\"
                }
                """, name);

        given()
                .header("Authorization", TestDataUserName.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .put("http://localhost:4111/api/v1/customer/profile")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body(Matchers.containsString("Name must contain two words with letters only"));
    }


    @Test
    public void updateProfileWithNullName() {
        String requestBody = "{\"name\": null}";

        given()
                .header("Authorization", TestDataUserName.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .put("http://localhost:4111/api/v1/customer/profile")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_INTERNAL_SERVER_ERROR); // 500
    }


    public static Stream<Arguments> validNames() {
        return Stream.of(
                Arguments.of("a b"),
                Arguments.of("ab cd"),
                Arguments.of("ab " + "a".repeat(48)),
                Arguments.of("ab " + "a".repeat(62)),
                Arguments.of("ab " + "a".repeat(97)),
                Arguments.of("ab " + "a".repeat(252)),
                Arguments.of("ab " + "a".repeat(997))
        );
    }

    @MethodSource("validNames")
    @ParameterizedTest
    public void updateProfileWithValidName(String name) {
        String requestBody = String.format(
                """
                {
                "name": \"%s\"
                }
                """, name);

        given()
                .header("Authorization", TestDataUserName.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .put("http://localhost:4111/api/v1/customer/profile")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_OK)
                .body("message", Matchers.equalTo("Profile updated successfully"))
                .body("customer.name", Matchers.equalTo(name));
    }

    //Тест с null - нужно уточнение как стоит его сделать так как мы должны получать не 500 но получаем
}
