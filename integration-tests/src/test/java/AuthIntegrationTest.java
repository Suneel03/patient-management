import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class AuthIntegrationTest {

    @BeforeAll
    static void setUp(){
        RestAssured.baseURI = "http://localhost:4004";
    }

    @Test
    public void shouldReturnOkWithValidToken(){
        //  3 important things --> 1.Arrange 2.act  3.assert

        //1.Arrange

        String loginPayload = """
                {
                    "email":"testuser@test.com",
                    "password":"password123"
                }
                """;

        //2 act action

        Response response = given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("token",notNullValue())
                .extract().response();

        //    3.assert
        System.out.println("Generated Token: " + response.jsonPath().getString("token"));

    }




    @Test
    public void shouldReturnUnauthorizedWithInvalidLogin(){
        //  3 important things --> 1.Arrange 2.act  3.assert

        //1.Arrange

        String loginPayload = """
                {
                    "email":"invalid_user@test.com",
                    "password":"wrongpassword"
                }
                """;

        //2 act action

        given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(401);



        //    3.assert no need for - unAuthorised
    }


}
