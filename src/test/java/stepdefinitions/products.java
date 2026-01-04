package stepdefinitions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static org.junit.Assert.assertEquals;

public class products
{
    public RequestSpecification httprequest;
    public Response response;
    public int status;
    @Given("when i hit the endpoint of get products api")
    public void when_i_hit_the_endpoint_of_get_products_api()
 {
     RestAssured.baseURI = "https://fakestoreapi.com";
     httprequest = RestAssured.given();



 }
    @When("I Pass URI in the request")
    public void i_pass_uri_in_the_request() {
        response = httprequest.get("/products");

    }
    @Then("I should get response status as {int}")
    public void i_should_get_response_status_as(Integer int1) {
        status = response.getStatusCode();
        assertEquals("status code miss match", int1.intValue(), status);

    }
    @Then("I should get product rate as {}")
    public void i_should_get_product_rate_as(String args)
    {


    }
}
