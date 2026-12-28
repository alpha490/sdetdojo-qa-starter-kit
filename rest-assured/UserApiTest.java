import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

/**
 * Thread-safe REST Assured starter using RequestSpecification (no mutable static baseURI).
 * Companion practice labs: https://sdetdojo.in/api-testing-practice-challenges.html
 */
public class UserApiTest {
  private final RequestSpecification spec = new RequestSpecBuilder()
      .setBaseUri("https://jsonplaceholder.typicode.com")
      .setContentType(ContentType.JSON)
      .build();

  @Test
  void fetchesUserWithExpectedFields() {
    given()
        .spec(spec)
        .pathParam("id", 1)
        .when()
        .get("/users/{id}")
        .then()
        .statusCode(200)
        .body("id", equalTo(1))
        .body("email", notNullValue())
        .body("company.name", notNullValue());
  }
}
