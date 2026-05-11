package ApiTest;

/**
 * Author : Gautham Sankar
 **/
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiAutomation {
    public static void main(String[] args) {

        // 1. Define the Base URL
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // 2. The Test Case (Given/When/Then structure)
        given()
                .header("Content-Type", "application/json")
                .when()
                .get("/users/1") // Endpoint to fetch user with ID 1
                .then()
                .assertThat()
                .statusCode(200) // Assert that the connection was successful
                .body("id", equalTo(1)) // Assert the ID is correct
                .body("username", equalTo("Bret")) // Assert the username matches
                .header("Content-Type", containsString("application/json"))
                .log().all(); // Prints the entire response to your console for debugging

        System.out.println("API Test Passed Successfully!");
    }
}