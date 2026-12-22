package api_test_junior;

import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.hamcrest.Matchers;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static io.restassured.RestAssured.given;

public class TestDataTransfer {
    public static String user1Token;
    public static int user1ProfileId;
    public static int user1ProfileId2;
    public static int user2ProfileId;

    static {
        String adminToken = given()
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "username": "admin", 
                        "password": "admin"
                        }
                        """)
                .when()
                .post("http://localhost:4111/api/v1/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .header("Authorization");

        user1Token = given()
                .header("Authorization",  adminToken)
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "username": "User11", 
                        "password": "Danila1!", 
                        "role": "USER"
                        }
                        """)
                .when()
                .post("http://localhost:4111/api/v1/admin/users")
                .then()
                .statusCode(201)
                .extract()
                .header("Authorization");

        String user2Token = given()
                .header("Authorization", adminToken)
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "username": "User21", 
                        "password": "Danila2!", 
                        "role": "USER"
                        }
                        """)
                .when()
                .post("http://localhost:4111/api/v1/admin/users")
                .then()
                .statusCode(201)
                .extract()
                .header("Authorization");

        given()
                .contentType(ContentType.JSON)
                .header("Authorization", user1Token)
                .body("""
                        {
                        "username": "User11", 
                        "password": "Danila1!"
                        }
                        """)
                .when()
                .post("http://localhost:4111/api/v1/auth/login")
                .then()
                .statusCode(200);



        user1ProfileId = given()
                .header("Authorization", user1Token)
                .contentType(ContentType.JSON)
                .when()
                .post("http://localhost:4111/api/v1/accounts")
                .then()
                .statusCode(201)
                .extract()
                .path("id");

        deposit(5000); // Предъусловие - чтобы был баланс на аккаунте для переводов
        deposit(5000);
        deposit(5000);
        deposit(5000);
        deposit(5000);
        deposit(1);



        user1ProfileId2 = given()
                .header("Authorization", user1Token)
                .contentType(ContentType.JSON)
                .when()
                .post("http://localhost:4111/api/v1/accounts")
                .then()
                .statusCode(201)
                .extract()
                .path("id");


        given()
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "username": "User21", 
                        "password": "Danila2!"
                        }
                        """)
                .when()
                .post("http://localhost:4111/api/v1/auth/login")
                .then()
                .statusCode(200);


        user2ProfileId = given()
                .header("Authorization", user2Token)
                .contentType(ContentType.JSON)
                .when()
                .post("http://localhost:4111/api/v1/accounts")
                .then()
                .statusCode(201)
                .extract()
                .path("id");

    }

    static void deposit (int balance) {
        String requestBody = String.format(
                """
                        {
                        "id": %s,
                        "balance": %s
                        }
                        """, TestDataTransfer.user1ProfileId, balance);
        given()
                .header("Authorization", TestDataTransfer.user1Token)
                .body(requestBody)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .post("http://localhost:4111/api/v1/accounts/deposit")
                .then()
                .statusCode(HttpStatus.SC_OK);
    }

    private TestDataTransfer() {
    }
}
