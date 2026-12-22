package api_test_junior;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class TestDataDeposit {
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
                        "username": "User1", 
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
                        "username": "User2", 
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
                        "username": "User1", 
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
                        "username": "User2", 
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

    private TestDataDeposit() {
    }
}
