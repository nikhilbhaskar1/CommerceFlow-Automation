package com.commerceflow.api;
import com.commerceflow.config.Settings;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
public class PostsApiTests {
 @Test(groups={"api","smoke"}) public void getPostById() {
  given().baseUri(Settings.apiUrl()).when().get("/posts/1").then().statusCode(200).body("id",equalTo(1)).body("userId",equalTo(1)).body("title",not(emptyOrNullString()));
 }
 @Test(groups={"api","regression"}) public void listPostsHasEntries() {
  given().baseUri(Settings.apiUrl()).when().get("/posts").then().statusCode(200).body("size()",greaterThan(0));
 }
 @Test(groups={"api","regression"}) public void createPostReturnsCreated() {
  given().baseUri(Settings.apiUrl()).contentType(ContentType.JSON).body("{\"title\":\"QA demo\",\"body\":\"sample\",\"userId\":1}")
   .when().post("/posts").then().statusCode(201).body("title",equalTo("QA demo")).body("id",notNullValue());
 }
 @Test(groups={"api","negative"}) public void unknownPostReturnsNotFound() {
  given().baseUri(Settings.apiUrl()).when().get("/posts/999999").then().statusCode(404);
 }
}
