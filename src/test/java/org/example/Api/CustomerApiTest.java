package org.example.Api;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CustomerApiTest {

    private  CustomerApi customerApi;

    @BeforeClass
    public  void setUp()
    {
        ApiBase.setUp();
        customerApi = new CustomerApi();

    }

    @Test
    public  void createAndGetCustomer() {

        String requestBody = """
                
                {"firstName":"John",
                "lastName":"Henry",
                  "age": 30,
                  "email": "john.smith@test.com"
                
                } 
                """;

        System.out.println("******** API TEST STARTED ********");

        Response response = customerApi.createCustomer(requestBody);
        int customerId = response.jsonPath().getInt("id");

        System.out.println("Created Customer ID: " + customerId);
        Response getResponse = customerApi.getCustomer(customerId);
        System.out.println("GET Response:");
        System.out.println(getResponse.asPrettyString());


        System.out.println("******** RESPONSE RECEIVED ********");

        System.out.println("******** RESPONSE RECEIVED ********");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response:");
        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(), 201);

        Assert.assertEquals(response.jsonPath().getString("firstName"), "John");
        Assert.assertEquals(response.jsonPath().getString("lastName"), "Henry");
        Assert.assertEquals(
                response.jsonPath().getString("email"),
                "john.smith@test.com");

        String updateBody = """
                {
                    "firstName": "Johnny",
                    "age": 31
                }
                """;

        Response updateResponse = customerApi.updateCustomer(customerId,
                updateBody
        );
        System.out.println("Update Response:");
        System.out.println(updateResponse.asPrettyString());

        Assert.assertEquals(
                updateResponse.getStatusCode(),
                200
        );


        // Get response after update
        for (int attempt = 1; attempt < 3; attempt++) {
            Response finalResponse =
                    customerApi.getCustomer(customerId);
            if (finalResponse.statusCode() == 200)
                break;

            System.out.println("Final Customer:");
            System.out.println(finalResponse.asPrettyString());

            Assert.assertEquals(
                    finalResponse.getStatusCode(),
                    200
            );

            Assert.assertEquals(
                    finalResponse.jsonPath().getString("firstName"),
                    "Johnny"
            );
        }


    }

}
