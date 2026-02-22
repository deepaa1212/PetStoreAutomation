package api.test;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTests2 {

    Faker faker;
    User userPayload;
    Logger logger;



    @BeforeClass
    public void setupData() {
        logger = LogManager.getLogger(UserTests2.class);

        logger.info("========== Test Data Setup Started ==========");

        faker = new Faker();
        userPayload = new User();

        userPayload.setID(faker.number().numberBetween(1, 10000));
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstname(faker.name().firstName());
        userPayload.setLastname(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());
        userPayload.setPassword(faker.internet().password());
        userPayload.setPhone(faker.phoneNumber().phoneNumber());

        logger.info("Generated User Test Data: " + userPayload.toString());
        logger.info("========== Test Data Setup Completed ==========");
    }

    @Test(priority = 1)
    public void testPostUser() {

        logger.info("========== Creating New User ==========");
        logger.info("Sending POST request to create user");

        Response response = UserEndPoints2.createUser(userPayload);

        logger.info("Response Status Code: " + response.getStatusCode());
        logger.debug("Response Body: " + response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("User created successfully.");
    }

    @Test(priority = 2)
    public void testGetUser() {

        logger.info("========== Fetching Created User ==========");
        logger.info("Fetching user with username: " + userPayload.getUsername());

        Response response = UserEndPoints2.readUser(userPayload.getUsername());

        logger.info("Response Status Code: " + response.getStatusCode());
        logger.debug("Response Body: " + response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("User details retrieved successfully.");
    }

    @Test(priority = 3)
    public void testUpdateUser() {

        logger.info("========== Updating User Details ==========");

        userPayload.setFirstname(faker.name().firstName());
        userPayload.setLastname(faker.name().lastName());
        userPayload.setPhone(faker.phoneNumber().phoneNumber());

        logger.info("Updated Payload: " + userPayload.toString());

        Response response = UserEndPoints2.updateUser(userPayload.getUsername(), userPayload);

        logger.info("Update Response Status Code: " + response.getStatusCode());
        logger.debug("Update Response Body: " + response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("Validating updated user details...");

        Response validationResponse = UserEndPoints2.readUser(userPayload.getUsername());

        logger.info("Validation Status Code: " + validationResponse.getStatusCode());
        logger.debug("Validation Response Body: " + validationResponse.asPrettyString());

        Assert.assertEquals(validationResponse.getStatusCode(), 200);

        logger.info("User update validated successfully.");
    }

    @Test(priority = 4)
    public void testDeleteUser() {

        logger.info("========== Deleting User ==========");
        logger.info("Deleting user with username: " + userPayload.getUsername());

        Response response = UserEndPoints2.deleteUser(userPayload.getUsername());

        logger.info("Delete Response Status Code: " + response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("User deleted successfully.");
    }
}